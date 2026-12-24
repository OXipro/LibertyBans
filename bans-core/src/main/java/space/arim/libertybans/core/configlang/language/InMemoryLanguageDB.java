package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.language.db.ILanguageDB;

import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryLanguageDB implements ILanguageDB {

	private final ConcurrentHashMap<UUID, Locale> data = new ConcurrentHashMap<>();

	@Override
	public boolean has(UUID playerId) {
		return playerId != null && data.containsKey(playerId);
	}

	@Override
	public Locale getLocale(UUID playerId) {
		return playerId == null ? null : data.get(playerId);
	}

	@Override
	public void setLocale(UUID playerId, Locale locale) {
		if (playerId == null || locale == null) {
			return;
		}
		data.put(playerId, locale);
	}
}
