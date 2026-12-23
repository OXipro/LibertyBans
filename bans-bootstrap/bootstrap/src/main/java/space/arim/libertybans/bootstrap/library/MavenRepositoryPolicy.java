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

package space.arim.libertybans.bootstrap.library;

import net.byteflux.libby.LibraryManager;
import space.arim.libertybans.bootstrap.logger.BootstrapLogger;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * Selects Libby Maven repositories from the process environment.
 */
public final class MavenRepositoryPolicy {

	public static final String ENV_LIBBY_MAVEN_REPO = "LIBBY_MAVEN_REPO";

	public static final String ARIM_LESSER_GPL3 = "https://mvn-repo.arim.space/lesser-gpl3/";
	public static final String ARIM_GPL3 = "https://mvn-repo.arim.space/gpl3/";

	private final String primaryRepository;

	public MavenRepositoryPolicy(String primaryRepository) {
		this.primaryRepository = primaryRepository;
	}

	public static MavenRepositoryPolicy fromEnvironment() {
		return fromEnvironment(System::getenv);
	}

	public static MavenRepositoryPolicy fromEnvironment(Function<String, String> environment) {
		Objects.requireNonNull(environment, "environment");
		String raw = environment.apply(ENV_LIBBY_MAVEN_REPO);
		if (raw == null) {
			return new MavenRepositoryPolicy(null);
		}
		String trimmed = raw.trim();
		if (trimmed.isEmpty()) {
			return new MavenRepositoryPolicy(null);
		}
		return new MavenRepositoryPolicy(trimmed);
	}

	public Optional<String> primaryRepository() {
		return Optional.ofNullable(primaryRepository);
	}

	public void apply(LibraryManager libraryManager, BootstrapLogger logger) {
		Objects.requireNonNull(libraryManager, "libraryManager");
		Objects.requireNonNull(logger, "logger");
		if (primaryRepository != null) {
			libraryManager.addRepository(primaryRepository);
			logger.info("Libby using LIBBY_MAVEN_REPO as primary repository: " + primaryRepository);
		} else {
			logger.info("Libby using default Maven Central as primary repository");
		}
		libraryManager.addMavenCentral();
		libraryManager.addRepository(ARIM_LESSER_GPL3);
		libraryManager.addRepository(ARIM_GPL3);
	}
}
