package space.arim.libertybans.env.velocity;

import com.velocitypowered.api.proxy.Player;

import java.util.Locale;

final class VelocityLocales {

	private VelocityLocales() {}

	static Locale of(Player player) {
		try {
			return player.getEffectiveLocale();
		} catch (RuntimeException ignored) {
			return player.getPlayerSettings() == null ? null : player.getPlayerSettings().getLocale();
		}
	}
}
