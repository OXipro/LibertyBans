package space.arim.libertybans.core.configlang.language;

import java.util.Locale;
import java.util.UUID;

public final class PlayerLanguageRequest {

	private final UUID id;
	private final String ip;
	private final Locale clientLocale;

	public PlayerLanguageRequest(UUID id, String ip, Locale clientLocale) {
		this.id = id;
		this.ip = ip;
		this.clientLocale = clientLocale;
	}

	public UUID id() {
		return id;
	}

	public String ip() {
		return ip;
	}

	public Locale clientLocale() {
		return clientLocale;
	}
}
