package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.platformsupport.api.IPlatformSupport;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.meta.ItemMeta;

import java.time.Duration;
import java.util.List;

final class RecordingPlatformSupport implements IPlatformSupport {

	boolean sent;

	@Override
	public String getDisplayName() {
		return "test";
	}

	@Override
	public void sendPlayerMessage(Player player, String message) {
		sent = true;
	}

	@Override
	public void sendPlayerTitle(Player player, String title, String subTitle, Duration fadeIn, Duration stay, Duration fadeOut) {}

	@Override
	public void sendPlayerAction(Player player, String action) {}

	@Override
	public void kickPlayer(Player player, String reason) {}

	@Override
	public void disallowPlayerLoginEventMessage(PlayerLoginEvent event, String message) {}

	@Override
	public void disallowPreLogin(AsyncPlayerPreLoginEvent event, String message) {}

	@Override
	public void teleport(Player player, Location location) {}

	@Override
	public void teleport(Player player, Location location, PlayerTeleportEvent.TeleportCause cause) {}

	@Override
	public void teleport(Entity entity, Location location) {}

	@Override
	public ItemMeta setItemDisplayName(ItemMeta meta, String displayName) {
		return meta;
	}

	@Override
	public ItemMeta setItemLore(ItemMeta meta, List<String> lore) {
		return meta;
	}

	@Override
	public ItemMeta addLineItemLore(ItemMeta meta, List<String> loreToAdd) {
		return meta;
	}

	@Override
	public Inventory createInventoryWithTitle(InventoryHolder inventoryHolder, int slots, String title) {
		return null;
	}
}
