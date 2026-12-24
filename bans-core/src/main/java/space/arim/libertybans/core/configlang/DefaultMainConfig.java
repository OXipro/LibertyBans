package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.IConfigFile;

import java.util.List;

import static space.arim.libertybans.core.configlang.MainConfigPaths.*;

public final class DefaultMainConfig {

	private DefaultMainConfig() {}

	public static IConfigFile create(ConfigFileFactory files) {
		IConfigFile config = files.open("config.yml");
		applyDefaults(config);
		files.persist(config);
		return config;
	}

	public static void applyDefaults(IConfigFile config) {
		config.addDefault(LANGUAGE_CLIENT_LOCALE, true);
		config.addDefault(LANGUAGE_IP, true);
		config.addDefault(LANGUAGE_FALLBACK, "en_US");

		config.addDefault(DATE_FORMAT, "dd/MM/yyyy kk:mm");
		config.addDefault(DATE_TIMEZONE, "default");

		config.addDefault(REASONS_PERMIT_BLANK, false);
		config.addDefault(REASONS_UNSPECIFIED_BEHAVIOR, "SUBSTITUTE_DEFAULT");
		config.addDefault(REASONS_DEFAULT, "No reason stated.");

		config.addDefault(DURATION_PERMISSIONS_ENABLE, false);
		config.addDefault(DURATION_PERMISSIONS_TO_CHECK, List.of("perm", "30d", "10d", "4h"));

		config.addDefault(ENFORCEMENT_ADDRESS_STRICTNESS, "NORMAL");
		config.addDefault(ENFORCEMENT_ALTS_AUTO_SHOW_ENABLE, false);
		config.addDefault(ENFORCEMENT_ALTS_AUTO_SHOW_WHICH, "ALL_ALTS");
		config.addDefault(ENFORCEMENT_ALTS_AUTO_SHOW_BYPASS, false);
		config.addDefault(ENFORCEMENT_CONNECTION_LIMITER_ENABLE, false);
		config.addDefault(ENFORCEMENT_CONNECTION_LIMITER_LIMIT, 5);
		config.addDefault(ENFORCEMENT_CONNECTION_LIMITER_DURATION, 1800);
		config.addDefault(ENFORCEMENT_MUTE_COMMANDS, List.of(
				"me", "say", "msg", "reply", "r", "whisper", "w", "tell", "t", "clan chat"));
		config.addDefault(ENFORCEMENT_ALT_EXPIRATION_ENABLE, false);
		config.addDefault(ENFORCEMENT_ALT_EXPIRATION_DAYS, 30);
		config.addDefault(ENFORCEMENT_ALTS_REGISTRY_SERVERS, List.of("auth", "server-name"));
		config.addDefault(ENFORCEMENT_ALTS_REGISTRY_ON_CONNECTION, true);
		config.addDefault(ENFORCEMENT_IP_WHITELIST_ENABLE, false);

		config.addDefault(UUID_SERVER_TYPE, "ONLINE");
		config.addDefault(UUID_WEB_API_RESOLVERS, List.of("MOJANG"));
		config.addDefault(UUID_FORCE_GEYSER_PREFIX, "");

		config.addDefault(COMMANDS_TAB_COMPLETE, true);
		config.addDefault(COMMANDS_TAB_OFFLINE_ENABLE, false);
		config.addDefault(COMMANDS_TAB_OFFLINE_RETENTION, 60 * 72);
		config.addDefault(COMMANDS_TAB_OFFLINE_REFRESH, 120);
		config.addDefault(COMMANDS_TAB_SAME_SERVER, true);
		config.addDefault(COMMANDS_TAB_DURATIONS_ENABLE, false);
		config.addDefault(COMMANDS_TAB_DURATIONS, List.of("perm", "30d", "10d", "4h"));
		config.addDefault(COMMANDS_ALIASES, List.of(
				"ban", "ipban", "ban-ip:ipban",
				"mute", "ipmute",
				"warn", "ipwarn",
				"kick", "ipkick",
				"unban", "unbanip",
				"unmute", "unmuteip",
				"unwarn", "unwarnip",
				"banlist",
				"mutelist",
				"history",
				"warns",
				"blame",
				"alts",
				"accounthistory"
		));
		config.addDefault(COMMANDS_COMPOSITE_VICTIMS, false);
		config.addDefault(COMMANDS_BLAME_ACTIVE_ONLY, true);
		config.addDefault(COMMANDS_SHOW_APPLICABLE_HISTORY, false);

		config.addDefault(PLATFORMS_GAME_SERVERS_PLUGIN_MESSAGING, false);
		config.addDefault(PLATFORMS_PROXIES_MULTIPLE, false);
		config.addDefault(PLATFORMS_PROXIES_ENFORCE_SWITCH, true);
		config.addDefault(PLATFORMS_FABRIC_DYNAMIC_COMMANDS, true);
	}
}
