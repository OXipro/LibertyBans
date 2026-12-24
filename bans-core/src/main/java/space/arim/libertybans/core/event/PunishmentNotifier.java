package space.arim.libertybans.core.event;

import space.arim.libertybans.api.punish.Punishment;

/**
 * Platform hook for punishment lifecycle notifications.
 */
public interface PunishmentNotifier {

	void notifyPunish(Punishment punishment, boolean silent);

	void notifyPardon(Punishment punishment, boolean silent);

	default void notifyEnforcement(java.util.UUID playerId, String eventKey) {}

	final class NoOp implements PunishmentNotifier {
		@Override
		public void notifyPunish(Punishment punishment, boolean silent) {}

		@Override
		public void notifyPardon(Punishment punishment, boolean silent) {}
	}
}
