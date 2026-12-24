package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.inject.Singleton;
import space.arim.api.jsonchat.adventure.ChatMessageComponentSerializer;
import space.arim.api.jsonchat.adventure.JsonSkFormattingSerializer;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.libertybans.bootstrap.StartupException;
import space.arim.libertybans.core.Part;
import space.arim.libertybans.core.config.Configs;
import space.arim.libertybans.core.config.MainConfig;
import space.arim.libertybans.core.config.MessagesConfig;
import space.arim.libertybans.core.config.ScopeConfig;
import space.arim.libertybans.core.config.SqlConfig;
import space.arim.libertybans.core.configlang.language.LanguageService;
import space.arim.libertybans.core.importing.ImportConfig;

import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Singleton
public class ConfigManager implements Configs, Part {

	private final Path folder;
	private final Adventure5Compat adventure5Compat;
	private final jakarta.inject.Provider<LanguageService> languageService;
	private final ConfigFileFactory files;

	private IConfigFile main;
	private IConfigFile sql;
	private IConfigFile imports;
	private IConfigFile scope;
	private IConfigFile cssdb;
	private ViewOptions viewOptions;
	private MainConfig mainView;
	private SqlConfig sqlView;
	private ImportConfig importView;
	private ScopeConfig scopeView;

	@Inject
	public ConfigManager(@Named("folder") Path folder, Adventure5Compat adventure5Compat,
						 jakarta.inject.Provider<LanguageService> languageService, ConfigFileFactory files) {
		this.folder = folder;
		this.adventure5Compat = adventure5Compat;
		this.languageService = languageService;
		this.files = files;
	}

	public ConfigManager(Path folder, Adventure5Compat adventure5Compat,
						 jakarta.inject.Provider<LanguageService> languageService) {
		this(folder, adventure5Compat, languageService, new StandaloneConfigFileFactory(folder));
	}

	@Override
	public void startup() {
		if (!reloadConfigs().join()) {
			throw new StartupException("Issue while loading configuration");
		}
	}

	@Override
	public void restart() {
		if (!reloadConfigs().join()) {
			throw new StartupException("Issue while reloading configuration");
		}
	}

	@Override
	public void shutdown() {}

	@Override
	public MainConfig getMainConfig() {
		return mainView;
	}

	@Override
	public MessagesConfig getMessagesConfig() {
		return languageService.get().fallbackMessages();
	}

	public MessagesConfig getMessagesConfig(UUID playerId) {
		return languageService.get().messagesFor(playerId);
	}

	@Override
	public SqlConfig getSqlConfig() {
		return sqlView;
	}

	@Override
	public ImportConfig getImportConfig() {
		return importView;
	}

	@Override
	public ScopeConfig getScopeConfig() {
		return scopeView;
	}

	public IConfigFile getMain() {
		return main;
	}

	public IConfigFile getCssdb() {
		return cssdb;
	}

	@Override
	public CompletableFuture<Boolean> reloadConfigs() {
		return CompletableFuture.supplyAsync(() -> {
			try {
				viewOptions = new ViewOptions(
						adventure5Compat,
						new ChatMessageComponentSerializer(new JsonSkFormattingSerializer(), adventure5Compat)
				);
				main = DefaultMainConfig.create(files);
				sql = files.open("sql.yml");
				ConfigLangView.seedDefaults(SqlConfig.class, sql);
				files.persist(sql);
				imports = files.open("import.yml");
				ConfigLangView.seedDefaults(ImportConfig.class, imports);
				files.persist(imports);
				scope = files.open("scope.yml");
				ConfigLangView.seedDefaults(ScopeConfig.class, scope);
				files.persist(scope);
				cssdb = files.open("cssdb.yml");
				cssdb.addDefault("enabled", false);
				cssdb.addDefault("database.provider", "postgresql");
				cssdb.addDefault("database.host", "localhost");
				cssdb.addDefault("database.port", 5432);
				cssdb.addDefault("database.database", "cssdb");
				cssdb.addDefault("database.username", "cssdb");
				cssdb.addDefault("database.password", "password");
				cssdb.addDefault("database.jdbcUrl",
						"jdbc:postgresql://{host}:{port}/{database}");
				files.persist(cssdb);
				space.arim.libertybans.core.configlang.language.BundledLanguages.install(files);

				rebuildViews();
				LanguageService languages = languageService.get();
				if (languages != null) {
					languages.reload();
				}
				return true;
			} catch (RuntimeException ex) {
				org.slf4j.LoggerFactory.getLogger(ConfigManager.class)
						.warn("Failed to reload configuration", ex);
				return false;
			}
		});
	}

	private void rebuildViews() {
		mainView = ConfigLangView.create(MainConfig.class, main, viewOptions);
		sqlView = ConfigLangView.create(SqlConfig.class, sql, viewOptions);
		importView = ConfigLangView.create(ImportConfig.class, imports, viewOptions);
		scopeView = ConfigLangView.create(ScopeConfig.class, scope, viewOptions);
	}
}
