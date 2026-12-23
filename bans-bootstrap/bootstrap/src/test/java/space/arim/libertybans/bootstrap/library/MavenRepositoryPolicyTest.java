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

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MavenRepositoryPolicyTest {

	@Test
	public void unsetWhenMissing() {
		MavenRepositoryPolicy policy = MavenRepositoryPolicy.fromEnvironment(key -> null);
		assertTrue(policy.primaryRepository().isEmpty());
	}

	@Test
	public void unsetWhenBlank() {
		MavenRepositoryPolicy policy = MavenRepositoryPolicy.fromEnvironment(key -> "   ");
		assertTrue(policy.primaryRepository().isEmpty());
	}

	@Test
	public void trimsConfiguredRepository() {
		MavenRepositoryPolicy policy = MavenRepositoryPolicy.fromEnvironment(
				Map.of(MavenRepositoryPolicy.ENV_LIBBY_MAVEN_REPO, "  https://nexus.example/repository/maven-public/  ")::get
		);
		assertEquals("https://nexus.example/repository/maven-public/", policy.primaryRepository().orElseThrow());
	}
}
