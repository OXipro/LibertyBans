package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.eventnotifier.api.IEventNotifier;
import com.oxipro.cmu.eventnotifier.api.NotifyContext;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import space.arim.libertybans.api.CompositeVictim;
import space.arim.libertybans.api.PlayerVictim;
import space.arim.libertybans.api.Victim;
import space.arim.libertybans.api.punish.Punishment;
import space.arim.libertybans.core.event.PunishmentNotifier;
import space.arim.libertybans.core.event.PunishmentNotifyKeys;

import java.util.UUID;

@Singleton
public final class SpigotPunishmentNotifier implements PunishmentNotifier {

	private final Server server;
	private final IEventNotifier eventNotifier;

	@Inject
	public SpigotPunishmentNotifier(Server server, IEventNotifier eventNotifier) {
		this.server = server;
		this.eventNotifier = eventNotifier;
	}

	@Override
	public void notifyPunish(Punishment punishment, boolean silent) {
		notifyVictim(punishment, PunishmentNotifyKeys.punish(punishment.getType()), silent);
	}

	@Override
	public void notifyPardon(Punishment punishment, boolean silent) {
		notifyVictim(punishment, PunishmentNotifyKeys.pardon(punishment.getType()), silent);
	}

	@Override
	public void notifyEnforcement(UUID playerId, String eventKey) {
		Player player = server.getPlayer(playerId);
		if (player == null) {
			return;
		}
		eventNotifier.notify(player, eventKey, new NotifyContext().placeholder("%TYPE%", eventKey));
	}

	private void notifyVictim(Punishment punishment, String eventKey, boolean silent) {
		UUID uuid = victimUuid(punishment.getVictim());
		if (uuid == null) {
			return;
		}
		Player player = server.getPlayer(uuid);
		if (player == null) {
			return;
		}
		eventNotifier.notify(player, eventKey, context(punishment, silent));
	}

	private static NotifyContext context(Punishment punishment, boolean silent) {
		return new NotifyContext()
				.placeholder("%TYPE%", punishment.getType().name())
				.placeholder("%REASON%", punishment.getReason())
				.placeholder("%ID%", Long.toString(punishment.getIdentifier()))
				.placeholder("%SILENT%", Boolean.toString(silent))
				.suffix(punishment.getType().name().toLowerCase());
	}

	private static UUID victimUuid(Victim victim) {
		if (victim instanceof PlayerVictim playerVictim) {
			return playerVictim.getUUID();
		}
		if (victim instanceof CompositeVictim compositeVictim) {
			return compositeVictim.getUUID();
		}
		return null;
	}
}
