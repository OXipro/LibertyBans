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

import net.byteflux.libby.Library;

import java.util.List;

public record RuntimeLibrary(String groupId, String artifactId, String version, List<Relocation> relocations) {

	public RuntimeLibrary {
		relocations = List.copyOf(relocations);
	}

	public static RuntimeLibrary relocated(String groupId, String artifactId, String version,
										   String fromPackage, String toPackage) {
		return new RuntimeLibrary(groupId, artifactId, version, List.of(Relocation.of(fromPackage, toPackage)));
	}

	public static RuntimeLibrary unrelocated(String groupId, String artifactId, String version) {
		return new RuntimeLibrary(groupId, artifactId, version, List.of());
	}

	public Library toLibbyLibrary() {
		Library.Builder builder = Library.builder()
				.groupId(groupId.replace(".", "{}"))
				.artifactId(artifactId)
				.version(version);
		for (Relocation relocation : relocations) {
			builder.relocate(relocation.from(), relocation.to());
		}
		return builder.build();
	}
}
