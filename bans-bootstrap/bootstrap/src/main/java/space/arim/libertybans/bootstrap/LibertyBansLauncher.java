/*
 * LibertyBans-bootstrap
 * Copyright © 2026 Anand Beh
 *
 * LibertyBans-bootstrap is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LibertyBans-bootstrap is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with LibertyBans-bootstrap. If not, see <https://www.gnu.org/licenses/>
 * and navigate to version 3 of the GNU Lesser General Public License.
 */

package space.arim.libertybans.bootstrap;

import space.arim.libertybans.bootstrap.classload.AttachableClassLoader;
import space.arim.libertybans.bootstrap.logger.BootstrapLogger;
import space.arim.libertybans.bootstrap.plugin.PluginInfo;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class LibertyBansLauncher {

	private final Path folder;
	private final BootstrapLogger logger;
	private final Platform platform;
	private final DistributionMode distributionMode;
	private final ClassLoader parentLoader;

	private LibertyBansLauncher(Path folder, BootstrapLogger logger, Platform platform,
								DistributionMode distributionMode, ClassLoader parentLoader) {
		this.folder = Objects.requireNonNull(folder, "folder");
		this.logger = Objects.requireNonNull(logger, "logger");
		this.platform = Objects.requireNonNull(platform, "platform");
		this.distributionMode = Objects.requireNonNull(distributionMode, "distributionMode");
		this.parentLoader = Objects.requireNonNull(parentLoader, "parentLoader");
	}

	public <P> Payload<P> getPayload(P plugin) {
		return new Payload<>(plugin, platform.platformId, folder);
	}

	public <P> Payload<P> getPayloadWith(P plugin, List<Object> attachments) {
		return new Payload<>(plugin, platform.platformId, folder, attachments);
	}

	private void migrateLegacyDirectory(Path oldPath, Path newPath) throws IOException {
		if (Files.exists(oldPath) && !Files.isDirectory(newPath)) {
			Files.move(oldPath, newPath);
			logger.info("Migrated legacy directory " + oldPath + " to " + newPath + ".");
		}
	}

	private void migrateLegacyDirectories(Path internalFolder) {
		Path newHyperSqlFolder = internalFolder.resolve("hypersql");
		Path newLibrariesFolder = internalFolder.resolve("libraries");
		try {
			Files.createDirectories(internalFolder);
			migrateLegacyDirectory(folder.resolve("hypersql"), newHyperSqlFolder);
			migrateLegacyDirectory(folder.resolve("libraries"), newLibrariesFolder);
		} catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
	}

	public CompletableFuture<ClassLoader> attemptLaunch() {
		Path internalFolder = folder.resolve("internal");
		migrateLegacyDirectories(internalFolder);

		AttachableClassLoader classLoader = new AttachableClassLoader("LibertyBans-ClassLoader", parentLoader);
		Set<Path> additionalLibraries;
		try {
			if (distributionMode == DistributionMode.JAR_OF_JARS) {
				Path librariesFolder = internalFolder.resolve("libraries");
				Files.createDirectories(librariesFolder);
				for (DependencyBundle bundle : DependencyBundle.values()) {
					attachNestedBundle(bundle, librariesFolder, classLoader);
				}
			}
			boolean versionChanged;
			{
				Path storeVersionAt = internalFolder.resolve("last_known_version");
				String currentVersion = PluginInfo.VERSION;
				String lastVersion = null;
				if (Files.exists(storeVersionAt)) {
					lastVersion = Files.readString(storeVersionAt, StandardCharsets.UTF_8);
				}
				versionChanged = !currentVersion.equals(lastVersion);
				if (versionChanged) {
					Files.writeString(storeVersionAt, currentVersion, StandardCharsets.UTF_8);
					logger.info("Updated recorded version at " + storeVersionAt);
				}
			}
			Path addonsFolder = folder.resolve("addons");
			Files.createDirectories(addonsFolder);
			try (Stream<Path> addonStream = Files.list(addonsFolder)) {
				Set<Path> addonJars = addonStream
						.filter((library) -> library.getFileName().toString().endsWith(".jar"))
						.collect(Collectors.toCollection(HashSet::new));
				if (versionChanged || PluginInfo.VERSION.contains("SNAPSHOT")) {
					for (Path addonJar : addonJars) {
						String addonName = addonJar.getFileName().toString();
						URL jarResource = getClass().getResource("/dependencies/addon-jars/" + addonName);
						if (jarResource != null) {
							try (InputStream resourceInput = jarResource.openStream()) {
								Files.copy(resourceInput, addonJar, StandardCopyOption.REPLACE_EXISTING);
							}
						}
					}
				}
				logger.info(addonJars.isEmpty() ?
						"No addons detected" : "Detected " + addonJars.size() + " addon(s)"
				);
				additionalLibraries = addonJars;
			}
			Path attachmentsFolder = internalFolder.resolve("attachments");
			Files.createDirectories(attachmentsFolder);
			try (Stream<Path> attachments = Files.list(attachmentsFolder)) {
				attachments.forEach(additionalLibraries::add);
			}
		} catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
		additionalLibraries.forEach(classLoader::addJarPath);
		return CompletableFuture.completedFuture(classLoader);
	}

	private void attachNestedBundle(DependencyBundle bundle, Path librariesFolder,
									AttachableClassLoader classLoader) throws IOException {
		bundle.nestedBundle().extractTo(librariesFolder).stream()
				.sorted((left, right) -> Boolean.compare(
						!left.getFileName().toString().contains("flyway-patch"),
						!right.getFileName().toString().contains("flyway-patch")))
				.forEach(classLoader::addJarPath);
	}

	public static final class Builder {

		public Step0 folder(Path folder) {
			return new Step0(folder);
		}
	}

	public static final class Step0 {

		private final Path folder;

		private Step0(Path folder) {
			this.folder = folder;
		}

		public Step1 logger(BootstrapLogger logger) {
			return new Step1(folder, logger);
		}
	}

	public static final class Step1 {

		private final Path folder;
		private final BootstrapLogger logger;

		private Step1(Path folder, BootstrapLogger logger) {
			this.folder = folder;
			this.logger = logger;
		}

		public Step2 platform(Platform.Builder platform) {
			return new Step2(this, platform);
		}
	}

	public static final class Step2 {

		private final Step1 step1;
		private final Platform.Builder platform;

		private Step2(Step1 step1, Platform.Builder platform) {
			this.step1 = step1;
			this.platform = platform;
		}

		public FinalStep executor(Executor executor) {
			return new FinalStep(this);
		}
	}

	public static final class FinalStep {

		private final Step2 step2;
		private DistributionMode distributionMode;
		private ClassLoader parentLoader;

		private FinalStep(Step2 step2) {
			this.step2 = step2;
		}

		public FinalStep culpritFinder(CulpritFinder culpritFinder) {
			return this;
		}

		public FinalStep distributionMode(DistributionMode distributionMode) {
			this.distributionMode = distributionMode;
			return this;
		}

		public FinalStep parentLoader(ClassLoader parentLoader) {
			this.parentLoader = parentLoader;
			return this;
		}

		public LibertyBansLauncher build() {
			DistributionMode distributionMode = Objects.requireNonNullElseGet(this.distributionMode, () -> {
				if (getClass().getResource("/bans-executable_identifier") != null) {
					return DistributionMode.JAR_OF_JARS;
				}
				return DistributionMode.DEPLOY_AND_DOWNLOAD;
			});
			ClassLoader parentLoader = Objects.requireNonNullElse(this.parentLoader, getClass().getClassLoader());
			Step1 step1 = step2.step1;
			return new LibertyBansLauncher(
					step1.folder,
					step1.logger,
					step2.platform.build(step1.logger),
					distributionMode,
					parentLoader
			);
		}
	}
}
