package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import space.arim.libertybans.api.language.LanguagePaths;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class LanguageDefaults {

	private LanguageDefaults() {}

	static void apply(IConfigFile file) {
		file.addDefault(LanguagePaths.FANCY_NAME, "English");
		file.addDefault(LanguagePaths.ALL_PREFIX_ENABLE, true);
		file.addDefault(LanguagePaths.ALL_PREFIX_VALUE, "&6&lLibertyBans &r&8»&7 ");
		file.addDefault(LanguagePaths.ALL_BASE_PERMISSION_MESSAGE, "&cYou may not use this.");
		file.addDefault(LanguagePaths.ALL_NOT_FOUND_PLAYER, "&c&o%TARGET%&r&7 was not found online or offline.");
		file.addDefault(LanguagePaths.ALL_NOT_FOUND_UUID, "&c&o%TARGET%&r&7 is not a valid uuid.");
		file.addDefault(LanguagePaths.ALL_NOT_FOUND_PLAYER_OR_ADDRESS, "&c&o%TARGET%&r&7 was not found online or offline, and is not a valid IP address.");
		file.addDefault(LanguagePaths.ALL_USAGE, "&cUnknown sub command. Displaying usage:");
		file.addDefault(LanguagePaths.ALL_SCOPES_INVALID, "&cInvalid scope specified: &e%SCOPE_ARG%&c.");
		file.addDefault(LanguagePaths.ALL_SCOPES_NO_PERMISSION, "&cYou may not use scope &e%SCOPE%&c.");
		file.addDefault(LanguagePaths.ALL_SCOPES_NO_PERMISSION_FOR_DEFAULT, "&cYou may not use this command without specifying a scope.");
		file.addDefault(LanguagePaths.ADMIN_NO_PERMISSION, "&cSorry, you cannot use this.");
		file.addDefault(LanguagePaths.ADMIN_ELLIPSES, "&a...");
		file.addDefault(LanguagePaths.ADMIN_RELOADED, "&aReloaded");
		file.addDefault(LanguagePaths.ADMIN_RELOAD_FAILED, "&cAn error occurred reloading the configuration. Please check the server console.");
		file.addDefault(LanguagePaths.ADMIN_RESTARTED, "&aRestarted");
		file.addDefault(LanguagePaths.ADMIN_IMPORTING_IN_PROGRESS, "&cThere is already an import in progress.");
		file.addDefault(LanguagePaths.ADMIN_IMPORTING_STARTED, "&7Import has started. View your server console for details and progress.");
		file.addDefault(LanguagePaths.ADMIN_IMPORTING_USAGE, "&cUsage: /libertybans import <advancedban|litebans|vanilla|self>");
		file.addDefault(LanguagePaths.ADMIN_IMPORTING_COMPLETE, "&7Import completed.");
		file.addDefault(LanguagePaths.ADMIN_IMPORTING_FAILURE, "&cImport failed. View the server console for details.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_USAGE, "&cUsage: /libertybans addon <install|list|reload>");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_LISTING_MESSAGE, "&b&lAddons Installed");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_LISTING_LAYOUT, "&7- %ADDON%");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_INSTALL_USAGE, "&cUsage: /libertybans addon install <addon>");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_INSTALL_ALREADY_INSTALLED, "&aAddon &e%ADDON%&a is already installed or on the file system.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_INSTALL_DOES_NOT_EXIST, "&cCannot find &e%ADDON%&c among the standard addon packages. &7If you want to use an external or custom addon, please install the jar directly to plugins/LibertyBans/addons.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_INSTALL_INSTALLED, "&aInstalled addon &e%ADDON%&a. It will be loaded after the next server restart.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_USAGE, "&cUsage: /libertybans addon reload <addon>. To reload all addons, /libertybans reload will suffice.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_DOES_NOT_EXIST, "&cThat addon does not exist.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_SUCCESS, "&aReloaded addon &e%ADDON%&a.");
		file.addDefault(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_FAILED, "&cAn error occurred reloading addon configuration. Please check the server console.");
		file.addDefault(LanguagePaths.FORMATTING_ID_DISPLAY_SCRAMBLING_ALGORITHM, "NONE");
		file.addDefault(LanguagePaths.FORMATTING_ID_DISPLAY_NUMBER_OF_ALGORITHM_RUNS, 2);
		file.addDefault(LanguagePaths.FORMATTING_ID_DISPLAY_BASE, 10);
		file.addDefault(LanguagePaths.FORMATTING_ID_DISPLAY_CAPITALIZE_LETTERS_IN_DISPLAY, false);
		file.addDefault(LanguagePaths.FORMATTING_PERMANENT_ARGUMENTS, List.of("perm", "permanent", "permanently"));
		file.addDefault(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_DURATION, "Infinite");
		file.addDefault(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_RELATIVE, "Permanent");
		file.addDefault(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_ABSOLUTE, "Never");
		file.addDefault(LanguagePaths.FORMATTING_NO_TIME_REMAINING_DISPLAY, "N/A");
		file.addDefault(LanguagePaths.FORMATTING_VICTIM_DISPLAY_CENSOR_IP_ADDRESSES, false);
		file.addDefault(LanguagePaths.FORMATTING_VICTIM_DISPLAY_CENSORED_IP_ADDRESS, "<censored IP address>");
		file.addDefault(LanguagePaths.FORMATTING_VICTIM_DISPLAY_PLAYER_NAME_UNKNOWN, "-NameUnknown-");
		file.addDefault(LanguagePaths.FORMATTING_CONSOLE_ARGUMENTS, List.of("console"));
		file.addDefault(LanguagePaths.FORMATTING_CONSOLE_DISPLAY, "Console");
		file.addDefault(LanguagePaths.FORMATTING_GLOBAL_SCOPE_DISPLAY, "All servers");
		{
			Map<String, String> map = new LinkedHashMap<>();
			map.put("ban", "Ban");
			map.put("mute", "Mute");
			map.put("warn", "Warn");
			map.put("kick", "Kick");
			file.addDefault(LanguagePaths.FORMATTING_PUNISHMENT_TYPE_DISPLAY, map);
		}
		{
			Map<String, String> map = new LinkedHashMap<>();
			map.put("ban", "Banned");
			map.put("mute", "Muted");
			map.put("warn", "Warned");
			map.put("kick", "Kicked");
			file.addDefault(LanguagePaths.FORMATTING_PUNISHMENT_TYPE_VERB_DISPLAY, map);
		}
		file.addDefault(LanguagePaths.FORMATTING_PUNISHMENT_EXPIRED_DISPLAY_NOT_EXPIRED, "&7Not expired");
		file.addDefault(LanguagePaths.FORMATTING_PUNISHMENT_EXPIRED_DISPLAY_EXPIRED, "&cExpired");
		file.addDefault(LanguagePaths.FORMATTING_SILENCE_SILENT, "&7 [&f&oSilent&r&7]");
		file.addDefault(LanguagePaths.FORMATTING_SILENCE_NOT_SILENT, "");
		file.addDefault(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK, "No track");
		file.addDefault(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK_ID, "No track ID");
		file.addDefault(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK_NAMESPACE, "(none)");
		{
			Map<String, String> map = new LinkedHashMap<>();
			map.put("hacking", "Hacking");
			map.put("spam", "Spamming");
			file.addDefault(LanguagePaths.FORMATTING_TRACK_DISPLAY_TRACK_DISPLAY_NAMES, map);
		}
		file.addDefault(LanguagePaths.ADDITIONS_BANS_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_PERMISSION_DURATION, "&cYou may not do this for &e%DURATION%&c.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_USAGE, "&cUsage: /ban &e<player> [time] <reason>&c.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_EXEMPTED, "&c&o%TARGET%&r&7 cannot be banned.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_CONFLICTING, "&c&o%TARGET%&r&7 is already banned.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_SUCCESS_MESSAGE, "&aBanned &c&o%VICTIM%&r&a for &a&o%DURATION%&r&a because of &e&o%REASON%&r&a.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_SUCCESS_NOTIFICATION, "&c&o%OPERATOR%&r&7 banned &c&o%VICTIM%&r&7 for &a&o%DURATION%&r&7 because of &e&o%REASON%&r&7.");
		file.addDefault(LanguagePaths.ADDITIONS_BANS_LAYOUT, List.of("&7&lBanned", "&cDuration: &e%TIME_REMAINING%", "&7", "&c&lReason", "&7%REASON%", "&7", "&3&lAppeal Your Punishment", "&cWebsite: &7website", "&cDiscord: &7discord"));
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_PERMISSION_DURATION, "&cYou may not do this for &e%DURATION%&c.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_USAGE, "&cUsage: /mute &e<player> [time] <reason>&c.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_EXEMPTED, "&c&o%TARGET%&r&7 cannot be muted.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_CONFLICTING, "&c&o%TARGET%&r&7 is already muted.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_SUCCESS_MESSAGE, "&aMuted &c&o%VICTIM%&r&a for &a&o%DURATION%&r&a because of &e&o%REASON%&r&a.");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_SUCCESS_NOTIFICATION, "&c&o%OPERATOR%&r&7 muted &c&o%VICTIM%&r&7 for &a&o%DURATION%&r&7 because of &e&o%REASON%&r&7.%SILENCE%");
		file.addDefault(LanguagePaths.ADDITIONS_MUTES_LAYOUT, List.of("&7&lMuted", "&cDuration: &e%TIME_REMAINING%", "&7", "&c&lReason", "&7%REASON%"));
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_PERMISSION_DURATION, "&cYou may not do this for &e%DURATION%&c.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_USAGE, "&cUsage: /warn &e<player> [time] <reason>&c.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_EXEMPTED, "&c&o%TARGET%&r&7 cannot be warned.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_SUCCESS_MESSAGE, "&aWarned &c&o%VICTIM%&r&a for &a&o%DURATION%&r&a because of &e&o%REASON%&r&a.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_SUCCESS_NOTIFICATION, "&c&o%OPERATOR%&r&7 warned &c&o%VICTIM%&r&7 for &a&o%DURATION%&r&7 because of &e&o%REASON%&r&7.");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_LAYOUT, List.of("&7&lWarned", "&cDuration: &e%TIME_REMAINING%", "&7", "&c&lReason", "&7%REASON%"));
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_USAGE, "&cUsage: /kick &e<player> <reason>&c.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_EXEMPTED, "&c&o%TARGET%&r&7 cannot be kicked.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_SUCCESS_MESSAGE, "&aKicked &c&o%VICTIM%&r&a because of &e&o%REASON%&r&a.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_SUCCESS_NOTIFICATION, "&c&o%OPERATOR%&r&7 kicked &c&o%VICTIM%&r&7 because of &e&o%REASON%&r&7.");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_LAYOUT, List.of("&7&lKicked", "&7", "&c&lReason", "&7%REASON%"));
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_MUST_BE_ONLINE, "&c&o%TARGET%&r&7 must be online.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_USAGE, "&cUsage: /unban &e<player>&c.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_NOT_FOUND, "&c&o%TARGET%&r&7 is not banned.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_SUCCESS_MESSAGE, "&7Unbanned &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_BANS_SUCCESS_NOTIFICATION, "&c&o%UNOPERATOR%&r&7 unbanned &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_USAGE, "&cUsage: /unmute &e<player>&c.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_NOT_FOUND, "&c&o%TARGET%&r&7 is not muted.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_SUCCESS_MESSAGE, "&7Unmuted &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_MUTES_SUCCESS_NOTIFICATION, "&c&o%UNOPERATOR%&r&7 unmuted &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_PERMISSION_UUID, "&cYou may not do this to players.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_PERMISSION_IP_ADDRESS, "&cYou may not do this to IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_PERMISSION_BOTH, "&cYou may not do this to players and their IP addresses.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_USAGE, "&cUsage: /unwarn &e<player> <id>&c.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_NOT_FOUND, "&c&o%TARGET%&r&7 does not have a warn by &c&o%ID%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_SUCCESS_MESSAGE, "&7Unwarned &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_SUCCESS_NOTIFICATION, "&c&o%UNOPERATOR%&r&7 unwarned &c&o%VICTIM%&r&7.");
		file.addDefault(LanguagePaths.REMOVALS_WARNS_NOT_A_NUMBER, "&c&o%ID_ARG%&r&7 is not a number.");
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_USAGE, "&cUsage: /banlist &e[page]");
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_PER_PAGE, 10);
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_NO_PAGES, "&7There are no active bans.");
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_PERMISSION_COMMAND, "&7You may not view the banlist.");
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_LAYOUT_HEADER, List.of("&7[&eID&7] &e&oSubject", "&7Operator &8/ &7Reason &8/ &7Time Remaining", "&7"));
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_LAYOUT_BODY, List.of("&7[&e%ID%&7] &e&o%VICTIM%", "&7%OPERATOR% &8/ &7%REASON% &8/ &7%TIME_REMAINING%", "&7"));
		file.addDefault(LanguagePaths.LISTS_BAN_LIST_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans banlist %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_USAGE, "&cUsage: /mutelist &e[page]");
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_PER_PAGE, 10);
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_NO_PAGES, "&7There are no active mutes.");
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_PERMISSION_COMMAND, "&7You may not view the mutelist.");
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_HEADER, List.of("&7[&eID&7] &e&oSubject", "&7Operator &8/ &7Reason &8/ &7Time Remaining", "&7"));
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_BODY, List.of("&7[&e%ID%&7] &e&o%VICTIM%", "&7%OPERATOR% &8/ &7%REASON% &8/ &7%TIME_REMAINING%", "&7"));
		file.addDefault(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans mutelist %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.LISTS_HISTORY_USAGE, "&cUsage: /history &e<player> [page]");
		file.addDefault(LanguagePaths.LISTS_HISTORY_PER_PAGE, 10);
		file.addDefault(LanguagePaths.LISTS_HISTORY_NO_PAGES, "&c&o%TARGET%&r&7 has no history.");
		file.addDefault(LanguagePaths.LISTS_HISTORY_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.LISTS_HISTORY_PERMISSION_COMMAND, "&7You may not view history.");
		file.addDefault(LanguagePaths.LISTS_HISTORY_LAYOUT_HEADER, List.of("&7[&eID&7] &r&8/ &7Punishment Type", "&7Operator &8/ &7Reason &8/ &7Date Enacted", "&7"));
		file.addDefault(LanguagePaths.LISTS_HISTORY_LAYOUT_BODY, List.of("&7[&e%ID%&7] &r&7/ &7%TYPE%", "&7%OPERATOR% &8/ &7%REASON% &8/ &7%START_DATE%", "&7"));
		file.addDefault(LanguagePaths.LISTS_HISTORY_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans history %TARGET% %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.LISTS_WARNS_USAGE, "&cUsage: /warns &e<player> [page]");
		file.addDefault(LanguagePaths.LISTS_WARNS_PER_PAGE, 10);
		file.addDefault(LanguagePaths.LISTS_WARNS_NO_PAGES, "&c&o%TARGET%&r&7 has no warns.");
		file.addDefault(LanguagePaths.LISTS_WARNS_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.LISTS_WARNS_PERMISSION_COMMAND, "&7You may not view warns.");
		file.addDefault(LanguagePaths.LISTS_WARNS_LAYOUT_HEADER, List.of("&7[&eID&7] Operator &8/ &7Reason &8/ &7Time Remaining", "&7"));
		file.addDefault(LanguagePaths.LISTS_WARNS_LAYOUT_BODY, List.of("&7[&e%ID%&7] %OPERATOR% &8/ &7%REASON% &8/ &7%TIME_REMAINING%", "&7"));
		file.addDefault(LanguagePaths.LISTS_WARNS_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans warns %TARGET% %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.LISTS_BLAME_USAGE, "&cUsage: /blame &e<player> [page]");
		file.addDefault(LanguagePaths.LISTS_BLAME_PER_PAGE, 10);
		file.addDefault(LanguagePaths.LISTS_BLAME_NO_PAGES, "&c&o%TARGET%&r&7 has not punished any players.");
		file.addDefault(LanguagePaths.LISTS_BLAME_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.LISTS_BLAME_PERMISSION_COMMAND, "&7You may not use blame.");
		file.addDefault(LanguagePaths.LISTS_BLAME_LAYOUT_HEADER, List.of("&7[&eID&7] &e&oSubject &r&8/ &7Punishment Type", "&7Reason &8/ &7Date Enacted", "&7"));
		file.addDefault(LanguagePaths.LISTS_BLAME_LAYOUT_BODY, List.of("&7[&e%ID%&7] &e&o%VICTIM% &r&8 / &7%TYPE%", "&7%REASON% &8/ &7%START_DATE%", "&7"));
		file.addDefault(LanguagePaths.LISTS_BLAME_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans blame %TARGET% %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.MISC_UNKNOWN_ERROR, "&cAn unknown error occurred.");
		file.addDefault(LanguagePaths.MISC_SYNC_CHAT_DENIAL_MESSAGE, "&cSynchronous chat denied. &7Please try again.");
		{
			Map<String, String> map = new LinkedHashMap<>();
			map.put("YEARS", "%VALUE% years");
			map.put("MONTHS", "%VALUE% months");
			map.put("WEEKS", "%VALUE% weeks");
			map.put("DAYS", "%VALUE% days");
			map.put("HOURS", "%VALUE% hours");
			map.put("MINUTES", "%VALUE% minutes");
			file.addDefault(LanguagePaths.MISC_TIME_FRAGMENTS, map);
		}
		file.addDefault(LanguagePaths.MISC_TIME_FALLBACK_SECONDS, "%VALUE% seconds");
		file.addDefault(LanguagePaths.MISC_TIME_GRAMMAR_COMMA, true);
		file.addDefault(LanguagePaths.MISC_TIME_GRAMMAR_AND, "and ");
		file.addDefault(LanguagePaths.ALTS_COMMAND_HEADER, List.of("&7Alt account report for &c&o%TARGET%&7 follows.", "&7Strong possibility - Same address as banned player.", "&7Mere possibility - Linked to banned player by common past address"));
		file.addDefault(LanguagePaths.ALTS_COMMAND_SEPARATOR, "");
		file.addDefault(LanguagePaths.ALTS_COMMAND_FOOTER, "&7<Next Page>||ttp:Click for next page||cmd:/libertybans alts %TARGET% %NEXTPAGE_KEY%");
		file.addDefault(LanguagePaths.ALTS_COMMAND_USAGE, "&cUsage: /alts &e<player> [page]&c.");
		file.addDefault(LanguagePaths.ALTS_COMMAND_PERMISSION, "&cYou may not check alts.");
		file.addDefault(LanguagePaths.ALTS_COMMAND_NONE_FOUND, "&7Page does not exist.");
		file.addDefault(LanguagePaths.ALTS_COMMAND_OLDEST_FIRST, true);
		file.addDefault(LanguagePaths.ALTS_COMMAND_PER_PAGE, 10);
		file.addDefault(LanguagePaths.ALTS_AUTO_SHOW_HEADER, List.of("&c&o%TARGET%&7 may be an alt account. Some of the accounts they're linked to are listed below.", "&7Strong possibility - Same address as other player.", "&7Mere possibility - Linked to other player by common past address"));
		file.addDefault(LanguagePaths.ALTS_AUTO_SHOW_SEPARATOR, ", ");
		file.addDefault(LanguagePaths.ALTS_AUTO_SHOW_FOOTER, "");
		file.addDefault(LanguagePaths.ALTS_AUTO_SHOW_OLDEST_FIRST, true);
		file.addDefault(LanguagePaths.ALTS_AUTO_SHOW_LIMIT, 4);
		file.addDefault(LanguagePaths.ALTS_FORMATTING_LAYOUT, "%RELEVANT_USER% &r&7(per %ADDRESS%) at %DATE_RECORDED% - %DETECTION_KIND%");
		file.addDefault(LanguagePaths.ALTS_FORMATTING_NORMAL, "&cStrong possibility");
		file.addDefault(LanguagePaths.ALTS_FORMATTING_STRICT, "&eMere possibility");
		file.addDefault(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_BANNED, "&c&o%USERNAME%");
		file.addDefault(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_MUTED, "&e&o%USERNAME%");
		file.addDefault(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_NOT_PUNISHED, "&f&o%USERNAME%");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_USAGE, "&cUsage: /accounthistory <delete|list>");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_DELETE_USAGE, List.of("&cUsage: /accounthistory delete <user> <timestamp>.", "&7The timestamp is in unix seconds and is usually obtained from /accounthistory list"));
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_DELETE_PERMISSION, "&cYou may not delete recorded accounts.");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_DELETE_NO_SUCH_ACCOUNT, "&c%TARGET% has no recorded account for the specified timestamp.");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_DELETE_SUCCESS, "&7Successfully deleted the recorded account of &e%TARGET%");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_HEADER, "&7Known accounts report for &c&o%TARGET%&7 follows.");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_SEPARATOR, "\n");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_FOOTER, "&7<Next Page>||ttp:Click for next page||cmd:/libertybans accounthistory %TARGET% %NEXTPAGE_KEY%");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_USAGE, "&cUsage: /accounthistory list <user|ip> [page]");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_PERMISSION, "&cYou may not list recorded accounts.");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_NONE_FOUND, "&7Page %PAGE% does not exist.");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_LAYOUT, "%USERNAME% &r&7(on %ADDRESS%) at %DATE_RECORDED% (%DATE_RECORDED_RAW%)||ttp:&7Click to delete this stored account||cmd:/accounthistory delete %TARGET% %DATE_RECORDED_RAW%");
		file.addDefault(LanguagePaths.ACCOUNT_HISTORY_LISTING_PER_PAGE, 10);
		file.addDefault(LanguagePaths.IP_RECORDS_USAGE, "&cUsage: /libertybans ip-records <purge|whitelist>.");
		file.addDefault(LanguagePaths.IP_RECORDS_NOT_AN_ADDRESS, "&cArgument '%TARGET%' is not an IP address.");
		file.addDefault(LanguagePaths.IP_RECORDS_PURGE_PERMISSION, "&cYou may not use this command.");
		file.addDefault(LanguagePaths.IP_RECORDS_PURGE_SUCCESS, "&aDeleted &e%COUNT%&a records relating to &7%ADDRESS&a.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_NOT_ENABLED, "&cThis command is disabled (IP whitelisting is disabled in the configuration).");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_USAGE, "&cUsage: /libertybans ip-records whitelist <add|remove|list>");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_ADD_SUCCESS, "&aThe IP address &e%ADDRESS%&a was whitelisted.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_ADD_FAILED, "&cThe IP address &e%ADDRESS%&c is already whitelisted.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_ADD_PERMISSION, "&cYou may not add IPs to the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_SUCCESS, "&aThe IP address &e%ADDRESS%&a was removed from the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_FAILED, "&cThe IP address &e%ADDRESS%&c is not on the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_PERMISSION, "&cYou may not remove IPs from the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_USAGE, "&cUsage: /libertybans ip-records whitelist list [page].");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_PERMISSION, "&cYou may not view the list of IPs on the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_NO_PAGES, "&7There are no IP addresses on the whitelist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_MAX_PAGES, "&7Page &e%PAGE%&7 does not exist.");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_PER_PAGE, 10);
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_HEADER, List.of("&e&oIP address &r&7at <date whitelisted> (by <staff member>)"));
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_SEPARATOR, "\n");
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_FOOTER, List.of("&7Page &e%PAGE%&7.||ttp:Click for next page||cmd:/libertybans ip-records whitelist list %NEXTPAGE_KEY%"));
		file.addDefault(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_LAYOUT, "%ADDRESS% &r&7at %DATE_ADDED% (by %OPERATOR%)||ttp:&7Click to remove this IP address.||cmd:/libertybans ip-records whitelist remove %ADDRESS%");
		file.addDefault(LanguagePaths.ADDITIONS_WARNS_CONFLICTING, "&cUnable to add punishment due to a conflict, but a conflict is impossible. Please report this as a bug");
		file.addDefault(LanguagePaths.ADDITIONS_KICKS_CONFLICTING, "&cUnable to add punishment due to a conflict, but a conflict is impossible. Please report this as a bug");
		file.addDefault(LanguagePaths.USAGE_PAGE_NAVIGATION, "&ePage %PAGE%/%PAGES%. &7Use /libertybans usage <page> to navigate");
		file.addDefault(LanguagePaths.USAGE_ABOUT, String.join("\n",
				"&9----------------------------------------------------------",
				"&d&l%NAME% &r&e&l%VERSION% &7on %PLATFORM% %PLATFORM_VERSION%&r",
				"&7%DESCRIPTION%",
				"&7%URL%",
				"&9-- Contributors --",
				"&7Maintainers: %MAINTAINERS%",
				"&7Collaborators: %COLLABORATORS%",
				"&7Commended Users: %COMMENDED%",
				"&9----------------------------------------------------------"));
		file.addDefault(LanguagePaths.usageHeader("punish"), "&bPunish commands:");
		file.addDefault(LanguagePaths.usageLines("punish"), List.of(
				"&e/ban, /ipban &7- ban players",
				"&e/mute, /ipmute &7- mute players",
				"&e/warn, /ipwarn &7- warn players",
				"&e/kick, /ipkick &7- kick players"));
		file.addDefault(LanguagePaths.usageHeader("unpunish"), "&bUnpunish commands:");
		file.addDefault(LanguagePaths.usageLines("unpunish"), List.of(
				"&e/unban, /unbanip &7- undo a ban",
				"&e/unmute, /unmuteip &7- undo a mute",
				"&e/unwarn, /unwarnip &7- undo a warn"));
		file.addDefault(LanguagePaths.usageHeader("list"), "&bList commands:");
		file.addDefault(LanguagePaths.usageLines("list"), List.of(
				"&e/banlist &7- view active bans",
				"&e/mutelist &7- view active mutes",
				"&e/history &7- view a player's history",
				"&e/warns &7- view a player's warns",
				"&e/blame &7- view another staff member's punishments"));
		file.addDefault(LanguagePaths.usageHeader("alt-management"), "&bAlt management commands:");
		file.addDefault(LanguagePaths.usageLines("alt-management"), List.of(
				"&e/alts &7- detect alt accounts",
				"&e/accounthistory &7- list and modify stored join history"));
		file.addDefault(LanguagePaths.usageHeader("other"), "&bOther commands:");
		file.addDefault(LanguagePaths.usageLines("other"), List.of(
				"&e/libertybans &7usage - shows this",
				"&e/libertybans &7about - shows version and plugin information",
				"&e/libertybans &7debug - outputs debug information"));
		file.addDefault(LanguagePaths.usageHeader("admin"), "&bAdmin commands:");
		file.addDefault(LanguagePaths.usageLines("admin"), List.of(
				"&e/libertybans &7reload - reload config.yml and language configuration",
				"&e/libertybans &7restart - perform a full restart; reloads everything including database connections",
				"&e/libertybans &7addon - manage installed addons",
				"&e/libertybans &7import - imports from another plugin"));
		file.addDefault(LanguagePaths.ENFORCEMENT_CONNECTION_LIMIT,
				"There have been too many connections from your IP address recently");
		for (space.arim.libertybans.api.PunishmentType type : space.arim.libertybans.api.PunishmentType.values()) {
			String punish = "libertybans.punish." + type.name().toLowerCase();
			String pardon = "libertybans.pardon." + type.name().toLowerCase();
			file.addDefault(LanguagePaths.eventChat(punish), "&7You have been " + type.name().toLowerCase() + "ed. Reason: &f%REASON%");
			file.addDefault(LanguagePaths.eventTitle(punish), "&c" + type.name());
			file.addDefault(LanguagePaths.eventSubtitle(punish), "&7%REASON%");
			file.addDefault(LanguagePaths.eventActionbar(punish), "&c" + type.name() + " &7%REASON%");
			file.addDefault(LanguagePaths.eventChat(pardon), "&aYour " + type.name().toLowerCase() + " has been revoked.");
			file.addDefault(LanguagePaths.eventTitle(pardon), "&aPardon");
			file.addDefault(LanguagePaths.eventSubtitle(pardon), "&7" + type.name());
			file.addDefault(LanguagePaths.eventActionbar(pardon), "&a" + type.name() + " revoked");
		}
		for (String enforce : List.of("ban", "mute", "connection-limit")) {
			String key = "libertybans.enforce." + enforce;
			file.addDefault(LanguagePaths.eventChat(key), "&cEnforcement: " + enforce);
			file.addDefault(LanguagePaths.eventTitle(key), "&cEnforcement");
			file.addDefault(LanguagePaths.eventSubtitle(key), "&7" + enforce);
			file.addDefault(LanguagePaths.eventActionbar(key), "&c" + enforce);
		}
	}
}
