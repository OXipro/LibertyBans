/*
 * LibertyBans
 * Copyright © 2026 Anand Beh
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

package space.arim.libertybans.core.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.libertybans.api.language.LanguagePaths;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

public class StandardConfigsTest {

	@TempDir
	public Path folder;

	private StandardConfigs configs;

	@BeforeEach
	public void setup() {
		configs = new StandardConfigs(folder, new ConfigOptionsProvider(Adventure5Compat.DEFAULT));
	}

	@Test
	public void loadDefaults() {
		assertTrue(configs.reloadConfigs().join());
	}

	@Test
	public void loadAndReloadDefaults() {
		assumeTrue(configs.reloadConfigs().join());
		assertTrue(configs.reloadConfigs().join());
	}

	@ParameterizedTest
	@EnumSource
	public void copyAndValidateTranslations(Translation translation) throws IOException {
		Path langFolder = folder.resolve("languages");
		assertTrue(configs.reloadConfigs().join());

		String localeFile = switch (translation) {
			case ES -> "es_ES.yml";
			case RU -> "ru_RU.yml";
			case ZH_CN -> "zh_CN.yml";
			case HU -> "hu_HU.yml";
			case NO -> "no_NO.yml";
			case FR -> "fr_FR.yml";
			case ZH_TW -> "zh_TW.yml";
			case DE -> "de_DE.yml";
			case PL -> "pl_PL.yml";
			case JA -> "ja_JP.yml";
			case TR -> "tr_TR.yml";
		};
		Path langFile = langFolder.resolve(localeFile);
		assertTrue(Files.exists(langFile));
		String content = Files.readString(langFile);
		assertTrue(content.contains(LanguagePaths.FANCY_NAME) || content.contains("fancy-name"));
		assertFalse(content.contains("messages_en.yml"));
	}
}
