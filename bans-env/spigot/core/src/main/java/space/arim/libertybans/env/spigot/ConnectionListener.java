/*
 * LibertyBans
 * Copyright © 2022 Anand Beh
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
import jakarta.inject.Inject;
import net.kyori.adventure.text.Component;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent.Result;
import org.bukkit.plugin.Plugin;
import space.arim.libertybans.core.configlang.language.ConnectingPlayers;
import space.arim.libertybans.core.cssdb.CssdbService;
import space.arim.libertybans.core.env.ParallelisedListener;
import space.arim.libertybans.core.selector.Guardian;

import java.net.InetAddress;
import java.util.UUID;

public final class ConnectionListener extends ParallelisedListener<AsyncPlayerPreLoginEvent, Component> implements Listener {

	private final Plugin plugin;
	private final Guardian guardian;
	private final IPlatformSupport platformSupport;
	private final CssdbService cssdbService;
	private final ConnectingPlayers connectingPlayers;

	@Inject
	public ConnectionListener(Plugin plugin, Guardian guardian, IPlatformSupport platformSupport,
							  CssdbService cssdbService, ConnectingPlayers connectingPlayers) {
		this.plugin = plugin;
		this.guardian = guardian;
		this.platformSupport = platformSupport;
		this.cssdbService = cssdbService;
		this.connectingPlayers = connectingPlayers;
	}

	@Override
	public void register() {
		plugin.getServer().getPluginManager().registerEvents(this, plugin);
	}

	@Override
	public void unregister() {
		HandlerList.unregisterAll(this);
	}

	@EventHandler(priority = EventPriority.LOW)
	public void onConnectLow(AsyncPlayerPreLoginEvent event) {
		if (event.getLoginResult() != Result.ALLOWED) {
			debugPrematurelyDenied(event);
			return;
		}
		UUID uuid = event.getUniqueId();
		String name = event.getName();
		InetAddress address = event.getAddress();
		connectingPlayers.remember(uuid, address, null);
		cssdbService.loadPlayer(uuid);
		begin(event, guardian.executeAndCheckConnection(uuid, name, address));
	}

	@Override
	protected boolean isAllowed(AsyncPlayerPreLoginEvent event) {
		return event.getLoginResult() == Result.ALLOWED;
	}

	@EventHandler(priority = EventPriority.HIGH)
	public void onConnectHigh(AsyncPlayerPreLoginEvent event) {
		Component message = withdraw(event);
		if (message == null) {
			debugResultPermitted(event);
			return;
		}
		platformSupport.disallowPreLogin(event, ComponentMessages.toPlatformText(message));
		connectingPlayers.forget(event.getUniqueId());
		cssdbService.unloadPlayer(event.getUniqueId());
	}
}
