package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.configlang.api.language.Locales;
import org.bukkit.entity.Player;

import java.lang.reflect.Method;
import java.util.Locale;

final class SpigotLocales {

	private SpigotLocales() {}

	static Locale of(Player player) {
		try {
			Method method = player.getClass().getMethod("getLocale");
			Object value = method.invoke(player);
			if (value instanceof Locale locale) {
				return locale;
			}
			if (value instanceof String text && !text.isEmpty()) {
				return Locales.parse(text);
			}
		} catch (ReflectiveOperationException | IllegalArgumentException ignored) {
		}
		return null;
	}
}
