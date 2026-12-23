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

import java.util.ArrayList;
import java.util.List;

public final class LibraryCatalog {

	public static final String LIBS = "space.arim.libertybans.libs";

	private LibraryCatalog() {}

	public static List<RuntimeLibrary> librariesFor(PlatformLibraries platform) {
		List<RuntimeLibrary> libraries = new ArrayList<>();
		if (!platform.slf4jProvided()) {
			libraries.add(RuntimeLibrary.unrelocated("org.slf4j", "slf4j-api", LibraryVersions.SLF4J));
			libraries.add(RuntimeLibrary.unrelocated("org.slf4j", "slf4j-jdk14", LibraryVersions.SLF4J));
		}
		if (!platform.adventureProvided()) {
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-api", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-key", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "examination-api", LibraryVersions.EXAMINATION));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "examination-string", LibraryVersions.EXAMINATION));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-commons", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-json", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-gson", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-legacy", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-plain", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-minimessage", LibraryVersions.ADVENTURE));
			libraries.add(RuntimeLibrary.unrelocated("net.kyori", "option", LibraryVersions.KYORI_OPTION));
			if (platform.bukkit()) {
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-platform-bukkit", LibraryVersions.ADVENTURE_PLATFORM));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-platform-api", LibraryVersions.ADVENTURE_PLATFORM));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-platform-facet", LibraryVersions.ADVENTURE_PLATFORM));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-platform-viaversion", LibraryVersions.ADVENTURE_PLATFORM));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-bungeecord", LibraryVersions.ADVENTURE_PLATFORM));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-nbt", LibraryVersions.ADVENTURE_PLATFORM_LEGACY));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-gson-legacy-impl", LibraryVersions.ADVENTURE_PLATFORM_LEGACY));
				libraries.add(RuntimeLibrary.unrelocated("net.kyori", "adventure-text-serializer-json-legacy-impl", LibraryVersions.ADVENTURE_PLATFORM_LEGACY));
			}
		}
		if (platform.bukkit()) {
			libraries.add(RuntimeLibrary.relocated("org.yaml", "snakeyaml", LibraryVersions.SNAKEYAML,
					"org.yaml.snakeyaml", LIBS + ".snakeyaml"));
		}
		libraries.add(RuntimeLibrary.relocated("com.github.ben-manes.caffeine", "caffeine", LibraryVersions.CAFFEINE,
				"com.github.benmanes.caffeine", LIBS + ".caffeine"));
		libraries.add(RuntimeLibrary.relocated("org.jspecify", "jspecify", LibraryVersions.JSPECIFY,
				"org.jspecify", LIBS + ".jspecify"));
		libraries.add(RuntimeLibrary.relocated("jakarta.inject", "jakarta.inject-api", LibraryVersions.JAKARTA_INJECT,
				"jakarta.inject", LIBS + ".jakarta.inject"));

		libraries.add(RuntimeLibrary.relocated("com.zaxxer", "HikariCP", LibraryVersions.HIKARI,
				"com.zaxxer.hikari", LIBS + ".hikari"));
		libraries.add(RuntimeLibrary.relocated("org.hsqldb", "hsqldb", LibraryVersions.HSQLDB,
				"org.hsqldb", LIBS + ".hsqldb"));
		libraries.add(RuntimeLibrary.relocated("org.mariadb.jdbc", "mariadb-java-client", LibraryVersions.MARIADB,
				"org.mariadb.jdbc", LIBS + ".mariadb"));
		libraries.add(RuntimeLibrary.relocated("org.postgresql", "postgresql", LibraryVersions.POSTGRESQL,
				"org.postgresql", LIBS + ".postgresql"));
		libraries.add(RuntimeLibrary.relocated("org.flywaydb", "flyway-core", LibraryVersions.FLYWAY,
				"org.flywaydb", LIBS + ".flyway"));
		libraries.add(RuntimeLibrary.relocated("org.jooq", "jooq", LibraryVersions.JOOQ,
				"org.jooq", LIBS + ".jooq"));
		libraries.add(RuntimeLibrary.relocated("io.r2dbc", "r2dbc-spi", LibraryVersions.R2DBC_SPI,
				"io.r2dbc.spi", LIBS + ".r2dbc"));
		libraries.add(RuntimeLibrary.relocated("org.reactivestreams", "reactive-streams", LibraryVersions.REACTIVE_STREAMS,
				"org.reactivestreams", LIBS + ".reactivestreams"));
		libraries.add(RuntimeLibrary.relocated("jakarta.persistence", "jakarta.persistence-api", LibraryVersions.JAKARTA_PERSISTENCE,
				"jakarta.persistence", LIBS + ".jakarta.persistence"));
		libraries.add(RuntimeLibrary.relocated("space.arim.injector", "injector", LibraryVersions.SOLID_INJECTOR,
				"space.arim.injector", LIBS + ".injector"));
		libraries.add(RuntimeLibrary.relocated("space.arim.dazzleconf", "dazzleconf-core", LibraryVersions.DAZZLECONF,
				"space.arim.dazzleconf", LIBS + ".dazzleconf"));
		libraries.add(RuntimeLibrary.relocated("space.arim.dazzleconf", "dazzleconf-ext-snakeyaml", LibraryVersions.DAZZLECONF,
				"space.arim.dazzleconf", LIBS + ".dazzleconf"));
		libraries.add(RuntimeLibrary.relocated("com.github.seancfoley", "ipaddress", LibraryVersions.IPADDRESS,
				"inet.ipaddr", LIBS + ".ipaddr"));
		libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-chat", LibraryVersions.ARIMAPI,
				"space.arim.api", LIBS + ".arimapi"));
		libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-env", LibraryVersions.ARIMAPI,
				"space.arim.api", LIBS + ".arimapi"));
		libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-util-dazzleconf", LibraryVersions.ARIMAPI,
				"space.arim.api", LIBS + ".arimapi"));
		libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-util-web", LibraryVersions.ARIMAPI,
				"space.arim.api", LIBS + ".arimapi"));
		libraries.add(RuntimeLibrary.relocated("space.arim.managedwaits", "managedwaits", LibraryVersions.MANAGEDWAITS,
				"space.arim.managedwaits", LIBS + ".managedwaits"));
		if (platform.bukkit()) {
			libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-env-bukkit", LibraryVersions.ARIMAPI,
					"space.arim.api", LIBS + ".arimapi"));
			libraries.add(RuntimeLibrary.relocated("space.arim.morepaperlib", "morepaperlib", LibraryVersions.MOREPAPERLIB,
					"space.arim.morepaperlib", LIBS + ".morepaperlib"));
		}
		if (platform.velocity()) {
			libraries.add(RuntimeLibrary.relocated("space.arim.api", "arimapi-env-velocity", LibraryVersions.ARIMAPI,
					"space.arim.api", LIBS + ".arimapi"));
		}
		return List.copyOf(libraries);
	}
}
