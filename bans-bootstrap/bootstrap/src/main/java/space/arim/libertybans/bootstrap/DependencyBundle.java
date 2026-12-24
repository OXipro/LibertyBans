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

import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

public enum DependencyBundle {

	CAFFEINE(ProtectedLibrary.CAFFEINE),
	JAKARTA(ProtectedLibrary.JAKARTA_INJECT),
	KYORI(ProtectedLibrary.KYORI_ADVENTURE, ProtectedLibrary.KYORI_EXAMINATION),
	SELF_IMPLEMENTATION(),
	SLF4J(ProtectedLibrary.SLF4J_API, ProtectedLibrary.SLF4J_SIMPLE),
	SNAKEYAML(ProtectedLibrary.SNAKEYAML)
	;

	private final ProtectedLibrary[] protectedLibraries;

	DependencyBundle(ProtectedLibrary... protectedLibraries) {
		this.protectedLibraries = protectedLibraries;
	}

	Collection<ProtectedLibrary> protectedLibraries() {
		return List.of(protectedLibraries);
	}

	@Override
	public String toString() {
		return name().toLowerCase(Locale.ROOT).replace("_", "-");
	}

	ExtractNestedJars nestedBundle() {
		String jarResourceName = this + "-bundle.jar";
		URL jarResource = getClass().getResource("/dependencies/jars/" + jarResourceName);
		if (jarResource == null) {
			throw new IllegalStateException("Cannot find nested jar resource for " + this);
		}
		return new ExtractNestedJars(jarResource, jarResourceName);
	}
}
