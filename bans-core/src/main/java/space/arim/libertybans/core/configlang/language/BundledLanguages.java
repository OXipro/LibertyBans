package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import space.arim.libertybans.core.configlang.ConfigFileFactory;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class BundledLanguages {

	private BundledLanguages() {}

	public static Map<String, Locale> files() {
		Map<String, Locale> locales = new HashMap<>();
		locales.put("en_US", Locale.US);
		locales.put("de_DE", Locale.GERMANY);
		locales.put("es_ES", new Locale("es", "ES"));
		locales.put("fr_FR", Locale.FRANCE);
		locales.put("hu_HU", new Locale("hu", "HU"));
		locales.put("ja_JP", Locale.JAPAN);
		locales.put("no_NO", new Locale("no", "NO"));
		locales.put("pl_PL", new Locale("pl", "PL"));
		locales.put("ru_RU", new Locale("ru", "RU"));
		locales.put("tr_TR", new Locale("tr", "TR"));
		locales.put("zh_CN", Locale.SIMPLIFIED_CHINESE);
		locales.put("zh_TW", Locale.TRADITIONAL_CHINESE);
		return Map.copyOf(locales);
	}

	public static void install(ConfigFileFactory files) {
		for (Map.Entry<String, Locale> entry : files().entrySet()) {
			String resource = "languages/" + entry.getKey() + ".yml";
			if (BundledLanguages.class.getResource("/" + resource) == null && !entry.getKey().equals("en_US")) {
				continue;
			}
			IConfigFile file = files.open(resource);
			LanguageDefaults.apply(file);
			file.addDefault("fancy-name", entry.getValue().getDisplayName(Locale.ENGLISH));
			files.persist(file);
		}
	}
}
