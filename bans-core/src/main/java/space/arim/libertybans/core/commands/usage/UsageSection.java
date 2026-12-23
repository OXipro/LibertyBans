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
package space.arim.libertybans.core.commands.usage;

import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.platformsupport.text.MixedTextParser;
import net.kyori.adventure.text.Component;
import space.arim.libertybans.api.language.LanguagePaths;

import java.util.List;
import java.util.Locale;

enum UsageSection {

	PUNISH,
	UNPUNISH,
	LIST,
	ALT_MANAGEMENT,
	OTHER,
	ADMIN;

	String pathKey() {
		return name().toLowerCase(Locale.ROOT).replace('_', '-');
	}

	Component loadContent(ILanguage language) {
		MixedTextParser parser = MixedTextParser.INSTANCE;
		String header = language.getMessage(LanguagePaths.usageHeader(pathKey()));
		List<String> lines = language.getMessageAsList(LanguagePaths.usageLines(pathKey()));
		Component[] components = new Component[1 + (2 * lines.size())];
		components[0] = parser.parse(header);
		int n = 1;
		for (String command : lines) {
			components[n] = Component.newline();
			components[n + 1] = parser.parse(command);
			n += 2;
		}
		return Component.empty().children(List.of(components));
	}
}
