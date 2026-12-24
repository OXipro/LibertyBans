package space.arim.libertybans.core.configlang.language;

import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Locale;
import java.util.UUID;

public interface PlatformLocaleProbe {

	@Nullable Locale clientLocale(UUID playerId);

	@Nullable String ip(UUID playerId);

	final class None implements PlatformLocaleProbe {
		@Override
		public Locale clientLocale(UUID playerId) {
			return null;
		}

		@Override
		public String ip(UUID playerId) {
			return null;
		}
	}
}
