package space.arim.libertybans.core.configlang.language;

import jakarta.inject.Singleton;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.net.InetAddress;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Remembers locale and address for players who are connecting or online,
 * including the PreLogin window before a platform player object exists.
 */
@Singleton
public final class ConnectingPlayers {

	private final ConcurrentHashMap<UUID, Snapshot> players = new ConcurrentHashMap<>();

	public void remember(UUID playerId, @Nullable InetAddress address, @Nullable Locale locale) {
		if (playerId == null) {
			return;
		}
		players.compute(playerId, (ignored, previous) -> {
			InetAddress resolvedAddress = address != null ? address : previous == null ? null : previous.address;
			Locale resolvedLocale = locale != null ? locale : previous == null ? null : previous.locale;
			return new Snapshot(resolvedAddress, resolvedLocale);
		});
	}

	public void forget(UUID playerId) {
		if (playerId != null) {
			players.remove(playerId);
		}
	}

	public @Nullable InetAddress address(UUID playerId) {
		Snapshot snapshot = playerId == null ? null : players.get(playerId);
		return snapshot == null ? null : snapshot.address;
	}

	public @Nullable Locale locale(UUID playerId) {
		Snapshot snapshot = playerId == null ? null : players.get(playerId);
		return snapshot == null ? null : snapshot.locale;
	}

	private record Snapshot(@Nullable InetAddress address, @Nullable Locale locale) {}
}
