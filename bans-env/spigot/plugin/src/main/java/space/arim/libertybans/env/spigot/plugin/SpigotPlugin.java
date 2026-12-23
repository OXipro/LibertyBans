/*
 * LibertyBans
 * Copyright © 2025 Anand Beh
 *
 * LibertyBans is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * LibertyBans is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with LibertyBans. If not, see <https://www.gnu.org/licenses/>
 * and navigate to version 3 of the GNU Affero General Public License.
 */

package space.arim.libertybans.env.spigot.plugin;

import net.byteflux.libby.BukkitLibraryManager;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import space.arim.libertybans.bootstrap.BaseFoundation;
import space.arim.libertybans.bootstrap.Instantiator;
import space.arim.libertybans.bootstrap.LibertyBansLauncher;
import space.arim.libertybans.bootstrap.LibraryDetection;
import space.arim.libertybans.bootstrap.Payload;
import space.arim.libertybans.bootstrap.Platform;
import space.arim.libertybans.bootstrap.ProtectedLibrary;
import space.arim.libertybans.bootstrap.logger.BootstrapLogger;
import space.arim.libertybans.bootstrap.library.LibraryBootstrap;
import space.arim.libertybans.bootstrap.library.MavenRepositoryPolicy;
import space.arim.libertybans.bootstrap.library.PlatformLibraries;
import space.arim.libertybans.bootstrap.logger.JulBootstrapLogger;

import java.util.logging.Level;

public final class SpigotPlugin extends JavaPlugin {

	private BaseFoundation base;

	@Override
	public synchronized void onEnable() {
		if (base != null) {
			throw new IllegalStateException("Plugin enabled twice?");
		}
		base = initialize();
	}

	@Override
	public synchronized void onDisable() {
		BaseFoundation base = this.base;
		this.base = null;
		if (base == null) {
			getLogger().warning("LibertyBans wasn't launched; check your log for a startup error");
			return;
		}
		base.shutdown();
	}

	static Platform.Builder detectPlatform(JavaPlugin plugin) {
		class AdventureLibraryDetection implements LibraryDetection {
			@Override
			public boolean evaluatePresence(BootstrapLogger logger) {
				try {
					Class<?> audienceClass = Class.forName("net.kyori.adventure.audience.Audience");
					return audienceClass.isAssignableFrom(Player.class);
				} catch (ClassNotFoundException ex) {
					return false;
				}
			}
		}
		Server server = plugin.getServer();
		ClassLoader platformClassLoader = JavaPlugin.class.getClassLoader();
		return Platform
				.builder(Platform.Category.BUKKIT)
				.nameAndVersion(server.getName(), server.getVersion())
				.slf4jSupport(LibraryDetection.eitherOf(
						new LibraryDetection.Slf4jPluginLoggerMethod(plugin),
						new LibraryDetection.ByClassLoaderScan(ProtectedLibrary.SLF4J_API, platformClassLoader)
				))
				.kyoriAdventureSupport(new AdventureLibraryDetection())
				.caffeineProvided(new LibraryDetection.ByClassLoaderScan(ProtectedLibrary.CAFFEINE, platformClassLoader))
				.snakeYamlProvided(LibraryDetection.enabled());
	}

	static boolean slf4jProvided(JavaPlugin plugin) {
		try {
			plugin.getLogger();
			JavaPlugin.class.getMethod("getSLF4JLogger");
			return true;
		} catch (NoSuchMethodException ex) {
			return classPresent(ProtectedLibrary.SLF4J_API.sampleClass(), JavaPlugin.class.getClassLoader());
		}
	}

	static boolean adventureProvided() {
		try {
			Class<?> audienceClass = Class.forName("net.kyori.adventure.audience.Audience");
			return audienceClass.isAssignableFrom(Player.class);
		} catch (ClassNotFoundException ex) {
			return false;
		}
	}

	static boolean caffeineProvided() {
		return classPresent(ProtectedLibrary.CAFFEINE.sampleClass(), JavaPlugin.class.getClassLoader());
	}

	static boolean snakeYamlProvided() {
		return classPresent(ProtectedLibrary.SNAKEYAML.sampleClass(), JavaPlugin.class.getClassLoader());
	}

	private static boolean classPresent(String className, ClassLoader classLoader) {
		try {
			Class.forName(className, false, classLoader);
			return true;
		} catch (ClassNotFoundException ex) {
			return false;
		}
	}

	private BaseFoundation initialize() {
		JulBootstrapLogger bootstrapLogger = new JulBootstrapLogger(getLogger());
		BukkitLibraryManager libraryManager = new BukkitLibraryManager(this);
		new LibraryBootstrap(libraryManager, MavenRepositoryPolicy.fromEnvironment(), bootstrapLogger)
				.load(PlatformLibraries.forBukkit(slf4jProvided(this), adventureProvided()));

		LibertyBansLauncher launcher = new LibertyBansLauncher.Builder()
				.folder(getDataFolder().toPath())
				.logger(bootstrapLogger)
				.platform(Platform
						.builder(Platform.Category.BUKKIT)
						.nameAndVersion(getServer().getName(), getServer().getVersion()))
				.executor(Runnable::run)
				.parentLoader(getClass().getClassLoader())
				.build();
		Payload<JavaPlugin> payload = launcher.getPayload(this);
		ClassLoader launchLoader = launcher.attemptLaunch().join();
		BaseFoundation base;
		try {
			base = new Instantiator(
					"space.arim.libertybans.env.spigot.SpigotLauncher", launchLoader
			).invoke(payload);
		} catch (IllegalArgumentException | SecurityException | ReflectiveOperationException ex) {
			getLogger().log(Level.WARNING, "Failed to launch LibertyBans", ex);
			return null;
		}
		base.startup();
		return base;
	}

}
