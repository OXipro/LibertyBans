package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.defaults.LanguageSettingsConfigPaths;

public final class MainConfigPaths {

	private MainConfigPaths() {}

	public static final String LANGUAGE_CLIENT_LOCALE = LanguageSettingsConfigPaths.LANGUAGE_CLIENT_LOCALE;
	public static final String LANGUAGE_IP = LanguageSettingsConfigPaths.LANGUAGE_IP;
	public static final String LANGUAGE_FALLBACK = LanguageSettingsConfigPaths.LANGUAGE_FALLBACK;

	public static final String DATE_FORMAT = "date-formatting.format";
	public static final String DATE_TIMEZONE = "date-formatting.timezone";

	public static final String REASONS_PERMIT_BLANK = "reasons.permit-blank";
	public static final String REASONS_UNSPECIFIED_BEHAVIOR = "reasons.unspecified-reason-behavior";
	public static final String REASONS_DEFAULT = "reasons.default-reason";

	public static final String DURATION_PERMISSIONS_ENABLE = "duration-permissions.enable";
	public static final String DURATION_PERMISSIONS_TO_CHECK = "duration-permissions.permissions-to-check";

	public static final String ENFORCEMENT_ADDRESS_STRICTNESS = "enforcement.address-strictness";
	public static final String ENFORCEMENT_ALTS_AUTO_SHOW_ENABLE = "enforcement.alts-auto-show.enable";
	public static final String ENFORCEMENT_ALTS_AUTO_SHOW_WHICH = "enforcement.alts-auto-show.show-which-alts";
	public static final String ENFORCEMENT_ALTS_AUTO_SHOW_BYPASS = "enforcement.alts-auto-show.enable-bypass-permission";
	public static final String ENFORCEMENT_CONNECTION_LIMITER_ENABLE = "enforcement.connection-limiter.enable";
	public static final String ENFORCEMENT_CONNECTION_LIMITER_LIMIT = "enforcement.connection-limiter.limit";
	public static final String ENFORCEMENT_CONNECTION_LIMITER_DURATION = "enforcement.connection-limiter.duration-seconds";
	public static final String ENFORCEMENT_MUTE_COMMANDS = "enforcement.mute-commands";
	public static final String ENFORCEMENT_ALT_EXPIRATION_ENABLE = "enforcement.alt-account-expiration.enable";
	public static final String ENFORCEMENT_ALT_EXPIRATION_DAYS = "enforcement.alt-account-expiration.expiration-time-days";
	public static final String ENFORCEMENT_ALTS_REGISTRY_SERVERS = "enforcement.alts-registry.servers-without-ip-registration";
	public static final String ENFORCEMENT_ALTS_REGISTRY_ON_CONNECTION = "enforcement.alts-registry.should-register-on-connection";
	public static final String ENFORCEMENT_IP_WHITELIST_ENABLE = "enforcement.ip-whitelist.enable";

	public static final String UUID_SERVER_TYPE = "player-uuid-resolution.server-type";
	public static final String UUID_WEB_API_RESOLVERS = "player-uuid-resolution.web-api-resolvers";
	public static final String UUID_FORCE_GEYSER_PREFIX = "player-uuid-resolution.force-geyser-prefix";

	public static final String COMMANDS_TAB_COMPLETE = "commands.enable-tab-completion";
	public static final String COMMANDS_TAB_OFFLINE_ENABLE = "commands.tab-completion.offline-player-names.enable";
	public static final String COMMANDS_TAB_OFFLINE_RETENTION = "commands.tab-completion.offline-player-names.retention-minutes";
	public static final String COMMANDS_TAB_OFFLINE_REFRESH = "commands.tab-completion.offline-player-names.cache-refresh-seconds";
	public static final String COMMANDS_TAB_SAME_SERVER = "commands.tab-completion.use-only-players-on-same-server";
	public static final String COMMANDS_TAB_DURATIONS_ENABLE = "commands.tab-completion.punishment-durations.enable";
	public static final String COMMANDS_TAB_DURATIONS = "commands.tab-completion.punishment-durations.durations-to-supply";
	public static final String COMMANDS_ALIASES = "commands.aliases";
	public static final String COMMANDS_COMPOSITE_VICTIMS = "commands.use-composite-victims-by-default";
	public static final String COMMANDS_BLAME_ACTIVE_ONLY = "commands.blame-shows-active-only";
	public static final String COMMANDS_SHOW_APPLICABLE_HISTORY = "commands.show-applicable-for-history";

	public static final String PLATFORMS_GAME_SERVERS_PLUGIN_MESSAGING = "platforms.game-servers.use-plugin-messaging";
	public static final String PLATFORMS_PROXIES_MULTIPLE = "platforms.proxies.multiple-proxy-instances";
	public static final String PLATFORMS_PROXIES_ENFORCE_SWITCH = "platforms.proxies.enforce-server-switch";
	public static final String PLATFORMS_FABRIC_DYNAMIC_COMMANDS = "platforms.fabric.register-commands-dynamically";
}
