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
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.junit.jupiter.api.Test;
import space.arim.libertybans.api.language.LanguagePaths;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UsageSectionTest {

	private Component deserialize(String message) {
		return LegacyComponentSerializer.legacyAmpersand().deserialize(message);
	}

	@Test
	public void punish() {
		ILanguage language = mock(ILanguage.class);
		when(language.getMessage(LanguagePaths.usageHeader("punish"))).thenReturn("&bPunish commands:");
		when(language.getMessageAsList(LanguagePaths.usageLines("punish"))).thenReturn(List.of(
				"&e/ban, /ipban &7- ban players",
				"&e/mute, /ipmute &7- mute players",
				"&e/warn, /ipwarn &7- warn players",
				"&e/kick, /ipkick &7- kick players"
		));
		Component expected = TextComponent.ofChildren(
				deserialize("&bPunish commands:"),
				Component.newline(),
				deserialize("&e/ban, /ipban &7- ban players"),
				Component.newline(),
				deserialize("&e/mute, /ipmute &7- mute players"),
				Component.newline(),
				deserialize("&e/warn, /ipwarn &7- warn players"),
				Component.newline(),
				deserialize("&e/kick, /ipkick &7- kick players")
		);
		assertEquals(
				LegacyComponentSerializer.legacySection().serialize(expected),
				LegacyComponentSerializer.legacySection().serialize(UsageSection.PUNISH.loadContent(language))
		);
	}
}
