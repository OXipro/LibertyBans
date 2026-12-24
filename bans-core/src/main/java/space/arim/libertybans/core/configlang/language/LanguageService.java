package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.configlang.api.language.ILanguageManager;
import com.oxipro.cmu.configlang.api.language.LanguageSettings;
import com.oxipro.cmu.configlang.api.language.Locales;
import com.oxipro.cmu.configlang.api.language.db.ILanguageDB;
import com.oxipro.cmu.configlang.api.language.detection.ILanguageDetector;
import com.oxipro.cmu.configlang.common.langProvider.AddressLanguageProvider;
import com.oxipro.cmu.configlang.common.langProvider.IpLanguageDetector;
import com.oxipro.cmu.configlang.common.langProvider.PlayerLanguageResolver;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.inject.Provider;
import jakarta.inject.Singleton;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.libertybans.core.Part;
import space.arim.libertybans.core.config.MessagesConfig;
import space.arim.libertybans.core.configlang.ConfigFileFactory;
import space.arim.libertybans.core.cssdb.CssdbService;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public final class LanguageService implements Part, ILanguageManager {

	private final Path folder;
	private final Adventure5Compat adventure5Compat;
	private final Provider<CssdbService> cssdbService;
	private final PlatformLocaleProbe localeProbe;
	private final space.arim.libertybans.core.configlang.ConfigManager configManager;
	private final ConfigFileFactory files;

	private final Map<Locale, ILanguage> languages = new LinkedHashMap<>();
	private final Map<Locale, MessagesConfig> messagesByLocale = new ConcurrentHashMap<>();
	private LanguageSettings settings = LanguageSettings.defaults();
	private ILanguageDB languageDB = new InMemoryLanguageDB();
	private PlayerLanguageResolver<PlayerLanguageRequest> resolver;

	@Inject
	public LanguageService(@Named("folder") Path folder, Adventure5Compat adventure5Compat,
						   Provider<CssdbService> cssdbService, PlatformLocaleProbe localeProbe,
						   space.arim.libertybans.core.configlang.ConfigManager configManager,
						   ConfigFileFactory files) {
		this.folder = folder;
		this.adventure5Compat = adventure5Compat;
		this.cssdbService = cssdbService;
		this.localeProbe = localeProbe;
		this.configManager = configManager;
		this.files = files;
	}

	@Override
	public void startup() {
		reload();
	}

	@Override
	public void restart() {
		reload();
	}

	@Override
	public void shutdown() {
		languages.clear();
		messagesByLocale.clear();
	}

	public void reload() {
		settings = LanguageSettings.fromConfig(configManager.getMain());
		languageDB = cssdbService.get().languageDB();
		languages.clear();
		messagesByLocale.clear();

		addLanguage(Locale.US, English.create(files));
		BundledLanguages.install(files);
		copyBundledLanguages();
		loadExtraLanguageFiles();

		List<ILanguageDetector<PlayerLanguageRequest>> detectors = new ArrayList<>();
		if (settings.isClientLocaleEnabled()) {
			detectors.add(PlayerLanguageRequest::clientLocale);
		}
		if (settings.isIpLanguageEnabled()) {
			detectors.add(new AddressLanguageProvider<>(new IpLanguageDetector(), PlayerLanguageRequest::ip));
		}
		resolver = new PlayerLanguageResolver<>(languageDB, PlayerLanguageRequest::id, detectors);
	}

	private void copyBundledLanguages() {
		for (Map.Entry<String, Locale> entry : BundledLanguages.files().entrySet()) {
			if (languages.containsKey(entry.getValue())) {
				continue;
			}
			java.nio.file.Path path = folder.resolve("languages").resolve(entry.getKey() + ".yml");
			if (!java.nio.file.Files.exists(path)) {
				continue;
			}
			addLanguage(entry.getValue(), files.language(files.openFile(path)));
		}
	}

	private void loadExtraLanguageFiles() {
		Path languagesFolder = folder.resolve("languages");
		java.io.File dir = languagesFolder.toFile();
		java.io.File[] extra = dir.listFiles((unused, name) -> {
			String lower = name.toLowerCase(Locale.ROOT);
			return lower.endsWith(".yml") || lower.endsWith(".yaml");
		});
		if (extra == null) {
			return;
		}
		for (java.io.File file : extra) {
			Locale locale;
			try {
				locale = Locales.parse(stripExtension(file.getName()));
			} catch (IllegalArgumentException ex) {
				continue;
			}
			if (languages.containsKey(locale)) {
				continue;
			}
			addLanguage(locale, files.language(files.openFile(file.toPath())));
		}
	}

	private static String stripExtension(String name) {
		int dot = name.lastIndexOf('.');
		return dot > 0 ? name.substring(0, dot) : name;
	}

	@Override
	public void addLanguage(ILanguage language) {
		if (language != null) {
			addLanguage(language.getLocale(), language);
		}
	}

	@Override
	public void addLanguage(Locale locale, ILanguage language) {
		languages.put(locale, language);
	}

	@Override
	public ILanguage getLanguage(Locale locale) {
		ILanguage fallback = languages.get(settings.getFallbackLocale());
		if (fallback == null) {
			fallback = languages.get(Locale.US);
		}
		if (locale == null) {
			return fallback;
		}
		return languages.getOrDefault(locale, fallback);
	}

	@Override
	public ILanguage getPlayerLanguage(UUID playerUUID) {
		if (playerUUID == null) {
			return getLanguage(null);
		}
		if (languageDB.has(playerUUID)) {
			return getLanguage(languageDB.getLocale(playerUUID));
		}
		return getLanguage(resolve(new PlayerLanguageRequest(
				playerUUID,
				localeProbe.ip(playerUUID),
				localeProbe.clientLocale(playerUUID)
		)));
	}

	public ILanguage getPlayerLanguage(PlayerLanguageRequest request) {
		return getLanguage(resolve(request));
	}

	private Locale resolve(PlayerLanguageRequest request) {
		if (resolver == null) {
			return settings.getFallbackLocale();
		}
		Locale locale = resolver.resolveLocale(request, languages.keySet());
		return locale != null ? locale : settings.getFallbackLocale();
	}

	@Override
	public java.util.Set<Locale> getLocales() {
		return languages.keySet();
	}

	@Override
	public Locale getFallbackLocale() {
		return settings.getFallbackLocale();
	}

	@Override
	public void setFallbackLocale(Locale fallbackLocale) {
		settings = settings.withFallbackLocale(fallbackLocale);
	}

	@Override
	public void setPlayerLanguage(UUID playerId, Locale locale) {
		languageDB.setLocale(playerId, locale);
	}

	public MessagesConfig messagesFor(Locale locale) {
		ILanguage language = getLanguage(locale);
		return messagesByLocale.computeIfAbsent(language.getLocale(), ignored ->
				new LanguageMessages(language, adventure5Compat));
	}

	public MessagesConfig messagesFor(UUID playerId) {
		return messagesFor(getPlayerLanguage(playerId).getLocale());
	}

	public MessagesConfig fallbackMessages() {
		return messagesFor(settings.getFallbackLocale());
	}

	public LanguageSettings settings() {
		return settings;
	}
}
