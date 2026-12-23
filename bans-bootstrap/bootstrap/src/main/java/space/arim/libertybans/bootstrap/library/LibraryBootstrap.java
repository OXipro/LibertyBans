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

import java.util.List;
import java.util.Objects;

/**
 * Loads LibertyBans runtime libraries through Libby before services start.
 */
public final class LibraryBootstrap {

	private final LibraryManager libraryManager;
	private final MavenRepositoryPolicy repositoryPolicy;
	private final BootstrapLogger logger;

	public LibraryBootstrap(LibraryManager libraryManager, MavenRepositoryPolicy repositoryPolicy,
							BootstrapLogger logger) {
		this.libraryManager = Objects.requireNonNull(libraryManager, "libraryManager");
		this.repositoryPolicy = Objects.requireNonNull(repositoryPolicy, "repositoryPolicy");
		this.logger = Objects.requireNonNull(logger, "logger");
	}

	public void load(PlatformLibraries platform) {
		Objects.requireNonNull(platform, "platform");
		repositoryPolicy.apply(libraryManager, logger);
		List<RuntimeLibrary> libraries = LibraryCatalog.librariesFor(platform);
		logger.info("Loading " + libraries.size() + " runtime libraries with Libby");
		for (RuntimeLibrary library : libraries) {
			libraryManager.loadLibrary(library.toLibbyLibrary());
		}
		logger.info("Libby finished loading runtime libraries");
	}
}
