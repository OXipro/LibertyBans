package space.arim.libertybans.core.event;

import space.arim.libertybans.api.PunishmentType;

public final class PunishmentNotifyKeys {

	private PunishmentNotifyKeys() {}

	public static String punish(PunishmentType type) {
		return "libertybans.punish." + type.name().toLowerCase();
	}

	public static String pardon(PunishmentType type) {
		return "libertybans.pardon." + type.name().toLowerCase();
	}

	public static String enforceBan() {
		return "libertybans.enforce.ban";
	}

	public static String enforceMute() {
		return "libertybans.enforce.mute";
	}

	public static String enforceConnectionLimit() {
		return "libertybans.enforce.connection-limit";
	}
}
