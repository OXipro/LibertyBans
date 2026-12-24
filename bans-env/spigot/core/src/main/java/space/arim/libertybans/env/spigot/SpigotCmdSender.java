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

package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.platformsupport.api.IPlatformSupport;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import space.arim.api.env.AudienceRepresenter;
import space.arim.libertybans.api.Operator;
import space.arim.libertybans.core.config.InternalFormatter;
import space.arim.libertybans.core.env.AbstractCmdSender;
import space.arim.libertybans.core.env.Interlocutor;

import java.util.stream.Stream;

final class SpigotCmdSender extends AbstractCmdSender<CommandSender> {

	private final Plugin plugin;
	private final Interlocutor interlocutor;
	private final IPlatformSupport platformSupport;

	SpigotCmdSender(InternalFormatter formatter, Interlocutor interlocutor,
					AudienceRepresenter<CommandSender> audienceRepresenter,
					CommandSender sender, Operator operator, Plugin plugin, IPlatformSupport platformSupport) {
		super(formatter, interlocutor, audienceRepresenter, sender, operator);
		this.plugin = plugin;
		this.interlocutor = interlocutor;
		this.platformSupport = platformSupport;
	}

	@Override
	public void sendMessageNoPrefix(ComponentLike message) {
		if (getRawSender() instanceof Player player) {
			platformSupport.sendPlayerMessage(
					player,
					ComponentMessages.toPlatformText(interlocutor.filterIpAddresses(this, message).asComponent())
			);
			return;
		}
		super.sendMessageNoPrefix(message);
	}

	@Override
	public Stream<String> getPlayerNames() {
		return plugin.getServer().getOnlinePlayers().stream().map(Player::getName);
	}

	@Override
	public Stream<String> getPlayerNamesOnSameServer() {
		return getPlayerNames();
	}

	@Override
	public boolean hasPermission(String permission) {
		return getRawSender().hasPermission(permission);
	}
}
