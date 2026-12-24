package space.arim.libertybans.core.configlang.language;

import jakarta.inject.Inject;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Locale;
import java.util.UUID;

public final class ConnectingPlayersLocaleProbe implements PlatformLocaleProbe {

	private final ConnectingPlayers connectingPlayers;

	@Inject
	public ConnectingPlayersLocaleProbe(ConnectingPlayers connectingPlayers) {
		this.connectingPlayers = connectingPlayers;
	}

	@Override
	public @Nullable Locale clientLocale(UUID playerId) {
		return connectingPlayers.locale(playerId);
	}

	@Override
	public @Nullable String ip(UUID playerId) {
		var address = connectingPlayers.address(playerId);
		return address == null ? null : address.getHostAddress();
	}
}
