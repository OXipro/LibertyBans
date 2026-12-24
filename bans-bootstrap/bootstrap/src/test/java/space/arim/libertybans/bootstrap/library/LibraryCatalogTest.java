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

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LibraryCatalogTest {

	@Test
	public void paperUsesPlatformAdventure() {
		Set<String> artifacts = artifacts(LibraryCatalog.librariesFor(PlatformLibraries.forBukkit(true, true)));
		assertFalse(artifacts.contains("adventure-api"));
		assertFalse(artifacts.contains("adventure-platform-bukkit"));
		assertFalse(artifacts.contains("gson"));
		assertTrue(artifacts.contains("snakeyaml"));
		assertTrue(artifacts.contains("HikariCP"));
		assertTrue(artifacts.contains("morepaperlib"));
	}

	@Test
	public void spigotLoadsAdventureAndPlatform() {
		List<RuntimeLibrary> libraries = LibraryCatalog.librariesFor(PlatformLibraries.forBukkit(false, false));
		Set<String> artifacts = artifacts(libraries);
		assertTrue(artifacts.contains("slf4j-api"));
		assertTrue(artifacts.contains("adventure-api"));
		assertTrue(artifacts.contains("adventure-text-serializer-json"));
		assertTrue(artifacts.contains("adventure-text-minimessage"));
		assertTrue(artifacts.contains("adventure-platform-bukkit"));
		assertTrue(artifacts.contains("adventure-nbt"));
		assertTrue(artifacts.contains("option"));
		assertTrue(libraries.stream()
				.filter(library -> library.artifactId().startsWith("adventure-") || library.artifactId().equals("option"))
				.allMatch(library -> library.relocations().isEmpty()));
	}

	@Test
	public void velocitySkipsPlatformAdventure() {
		Set<String> artifacts = artifacts(LibraryCatalog.librariesFor(PlatformLibraries.forVelocity()));
		assertFalse(artifacts.contains("adventure-api"));
		assertFalse(artifacts.contains("adventure-platform-bukkit"));
		assertFalse(artifacts.contains("snakeyaml"));
		assertFalse(artifacts.contains("slf4j-api"));
		assertTrue(artifacts.contains("caffeine"));
		assertTrue(artifacts.contains("jspecify"));
		assertTrue(artifacts.contains("arimapi-env-velocity"));
	}

	private static Set<String> artifacts(List<RuntimeLibrary> libraries) {
		return libraries.stream().map(RuntimeLibrary::artifactId).collect(Collectors.toSet());
	}
}
