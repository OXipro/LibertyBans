package space.arim.libertybans.core.cssdb;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.db.ILanguageDB;
import com.oxipro.cmu.configlang.common.languagedb.CSSDBLanguageDB;
import com.oxipro.cssdb.CSSDB;
import com.oxipro.cssdb.cache.PlayerSettingCache;
import com.oxipro.cssdb.config.DBConfig;
import com.oxipro.cssdb.database.DatabaseFactory;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import space.arim.libertybans.core.Part;
import space.arim.libertybans.core.configlang.ConfigManager;
import space.arim.libertybans.core.configlang.language.InMemoryLanguageDB;
import space.arim.omnibus.util.ThisClass;

import java.util.UUID;

@Singleton
public final class CssdbService implements Part {

	private static final Logger logger = LoggerFactory.getLogger(ThisClass.get());

	private final ConfigManager configManager;

	private CSSDB cssdb;
	private ILanguageDB languageDB = new InMemoryLanguageDB();

	@Inject
	public CssdbService(ConfigManager configManager) {
		this.configManager = configManager;
	}

	@Override
	public void startup() {
		connect();
	}

	@Override
	public void restart() {
		shutdown();
		connect();
	}

	@Override
	public void shutdown() {
		if (cssdb != null) {
			cssdb.disconnect();
			cssdb = null;
		}
		languageDB = new InMemoryLanguageDB();
	}

	private void connect() {
		IConfigFile cssdbFile = configManager.getCssdb();
		if (!cssdbFile.getBoolean("enabled")) {
			logger.info("CSSDB is disabled; player languages are stored in memory only");
			languageDB = new InMemoryLanguageDB();
			return;
		}
		try {
			DBConfig dbConfig = DBConfig.fromConfigFile(cssdbFile);
			cssdb = new CSSDB(DatabaseFactory.create(dbConfig));
			cssdb.init();
			cssdb.getPlayerSettingsRepository().initTable();
			languageDB = new CSSDBLanguageDB(cssdb.getPlayerSettingCache(), cssdb.getPlayerSettingsRepository());
			logger.info("CSSDB connected for player language storage");
		} catch (RuntimeException ex) {
			logger.error("Failed to start CSSDB; player languages will be stored in memory only", ex);
			cssdb = null;
			languageDB = new InMemoryLanguageDB();
		}
	}

	public ILanguageDB languageDB() {
		return languageDB;
	}

	public void loadPlayer(UUID uuid) {
		PlayerSettingCache cache = cache();
		if (cache != null && uuid != null) {
			cache.load(uuid);
		}
	}

	public void unloadPlayer(UUID uuid) {
		PlayerSettingCache cache = cache();
		if (cache != null && uuid != null) {
			cache.unload(uuid);
		}
	}

	private PlayerSettingCache cache() {
		return cssdb == null ? null : cssdb.getPlayerSettingCache();
	}
}
