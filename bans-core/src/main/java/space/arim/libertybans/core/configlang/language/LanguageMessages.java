package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.language.ILanguage;
import net.kyori.adventure.text.Component;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.api.jsonchat.adventure.util.ComponentText;
import space.arim.libertybans.api.PunishmentType;
import space.arim.libertybans.api.language.LanguagePaths;
import space.arim.libertybans.core.alts.AccountHistorySection;
import space.arim.libertybans.core.alts.AddressWhitelistListLayout;
import space.arim.libertybans.core.alts.AltsSection;
import space.arim.libertybans.core.config.AdditionsSection;
import space.arim.libertybans.core.config.ListSection;
import space.arim.libertybans.core.config.MessagesConfig;
import space.arim.libertybans.core.config.PunishmentAdditionSection;
import space.arim.libertybans.core.config.RemovalsSection;
import space.arim.libertybans.core.config.VictimPermissionSection;
import space.arim.libertybans.core.config.displayid.IdAlgorithm;

import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.Set;

/**
 * Per-locale {@link MessagesConfig} backed by a {@link ILanguage} file.
 * All keys are {@link LanguagePaths} constants.
 */
public final class LanguageMessages implements MessagesConfig {

	private final LanguageSupport support;

	public LanguageMessages(ILanguage language, Adventure5Compat adventure5Compat) {
		this.support = new LanguageSupport(language, adventure5Compat);
	}

	@Override
	public MessagesConfig.All all() {
		return new N_ALL();
	}

	@Override
	public MessagesConfig.Admin admin() {
		return new N_ADMIN();
	}

	@Override
	public MessagesConfig.Formatting formatting() {
		return new N_FORMATTING();
	}

	@Override
	public AdditionsSection additions() {
		return new N_ADDITIONS();
	}

	@Override
	public RemovalsSection removals() {
		return new N_REMOVALS();
	}

	@Override
	public ListSection lists() {
		return new N_LISTS();
	}

	@Override
	public MessagesConfig.Misc misc() {
		return new N_MISC();
	}

	@Override
	public AltsSection alts() {
		return new N_ALTS();
	}

	@Override
	public AccountHistorySection accountHistory() {
		return new N_ACCOUNT_HISTORY();
	}

	@Override
	public MessagesConfig.IpRecordsSection ipRecords() {
		return new N_IP_RECORDS();
	}

	private final class N_ALL implements MessagesConfig.All {
		@Override
		public MessagesConfig.All.PrefixSection prefix() {
			return new N_ALL_PREFIX();
		}
		@Override
		public Component basePermissionMessage() {
			return support.component(LanguagePaths.ALL_BASE_PERMISSION_MESSAGE);
		}
		@Override
		public MessagesConfig.All.NotFound notFound() {
			return new N_ALL_NOT_FOUND();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ALL_USAGE);
		}
		@Override
		public MessagesConfig.All.Scopes scopes() {
			return new N_ALL_SCOPES();
		}
	}

	private final class N_ALL_PREFIX implements MessagesConfig.All.PrefixSection {
		@Override
		public boolean enable() {
			return support.bool(LanguagePaths.ALL_PREFIX_ENABLE);
		}
		@Override
		public Component value() {
			return support.component(LanguagePaths.ALL_PREFIX_VALUE);
		}
	}

	private final class N_ALL_NOT_FOUND implements MessagesConfig.All.NotFound {
		@Override
		public ComponentText player() {
			return support.text(LanguagePaths.ALL_NOT_FOUND_PLAYER);
		}
		@Override
		public ComponentText uuid() {
			return support.text(LanguagePaths.ALL_NOT_FOUND_UUID);
		}
		@Override
		public ComponentText playerOrAddress() {
			return support.text(LanguagePaths.ALL_NOT_FOUND_PLAYER_OR_ADDRESS);
		}
	}

	private final class N_ALL_SCOPES implements MessagesConfig.All.Scopes {
		@Override
		public ComponentText invalid() {
			return support.text(LanguagePaths.ALL_SCOPES_INVALID);
		}
		@Override
		public ComponentText noPermission() {
			return support.text(LanguagePaths.ALL_SCOPES_NO_PERMISSION);
		}
		@Override
		public Component noPermissionForDefault() {
			return support.component(LanguagePaths.ALL_SCOPES_NO_PERMISSION_FOR_DEFAULT);
		}
	}

	private final class N_ADMIN implements MessagesConfig.Admin {
		@Override
		public Component noPermission() {
			return support.component(LanguagePaths.ADMIN_NO_PERMISSION);
		}
		@Override
		public Component ellipses() {
			return support.component(LanguagePaths.ADMIN_ELLIPSES);
		}
		@Override
		public Component reloaded() {
			return support.component(LanguagePaths.ADMIN_RELOADED);
		}
		@Override
		public Component reloadFailed() {
			return support.component(LanguagePaths.ADMIN_RELOAD_FAILED);
		}
		@Override
		public Component restarted() {
			return support.component(LanguagePaths.ADMIN_RESTARTED);
		}
		@Override
		public MessagesConfig.Admin.Importing importing() {
			return new N_ADMIN_IMPORTING();
		}
		@Override
		public MessagesConfig.Admin.Addons addons() {
			return new N_ADMIN_ADDONS();
		}
	}

	private final class N_ADMIN_IMPORTING implements MessagesConfig.Admin.Importing {
		@Override
		public Component inProgress() {
			return support.component(LanguagePaths.ADMIN_IMPORTING_IN_PROGRESS);
		}
		@Override
		public Component started() {
			return support.component(LanguagePaths.ADMIN_IMPORTING_STARTED);
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADMIN_IMPORTING_USAGE);
		}
		@Override
		public Component complete() {
			return support.component(LanguagePaths.ADMIN_IMPORTING_COMPLETE);
		}
		@Override
		public Component failure() {
			return support.component(LanguagePaths.ADMIN_IMPORTING_FAILURE);
		}
	}

	private final class N_ADMIN_ADDONS implements MessagesConfig.Admin.Addons {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADMIN_ADDONS_USAGE);
		}
		@Override
		public MessagesConfig.Admin.Addons.Listing listing() {
			return new N_ADMIN_ADDONS_LISTING();
		}
		@Override
		public MessagesConfig.Admin.Addons.Install install() {
			return new N_ADMIN_ADDONS_INSTALL();
		}
		@Override
		public MessagesConfig.Admin.Addons.Reloading reloadAddon() {
			return new N_ADMIN_ADDONS_RELOAD_ADDON();
		}
	}

	private final class N_ADMIN_ADDONS_LISTING implements MessagesConfig.Admin.Addons.Listing {
		@Override
		public Component message() {
			return support.component(LanguagePaths.ADMIN_ADDONS_LISTING_MESSAGE);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ADMIN_ADDONS_LISTING_LAYOUT);
		}
	}

	private final class N_ADMIN_ADDONS_INSTALL implements MessagesConfig.Admin.Addons.Install {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADMIN_ADDONS_INSTALL_USAGE);
		}
		@Override
		public ComponentText alreadyInstalled() {
			return support.text(LanguagePaths.ADMIN_ADDONS_INSTALL_ALREADY_INSTALLED);
		}
		@Override
		public ComponentText doesNotExist() {
			return support.text(LanguagePaths.ADMIN_ADDONS_INSTALL_DOES_NOT_EXIST);
		}
		@Override
		public ComponentText installed() {
			return support.text(LanguagePaths.ADMIN_ADDONS_INSTALL_INSTALLED);
		}
	}

	private final class N_ADMIN_ADDONS_RELOAD_ADDON implements MessagesConfig.Admin.Addons.Reloading {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_USAGE);
		}
		@Override
		public Component doesNotExist() {
			return support.component(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_DOES_NOT_EXIST);
		}
		@Override
		public ComponentText success() {
			return support.text(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_SUCCESS);
		}
		@Override
		public Component failed() {
			return support.component(LanguagePaths.ADMIN_ADDONS_RELOAD_ADDON_FAILED);
		}
	}

	private final class N_FORMATTING implements MessagesConfig.Formatting {
		@Override
		public MessagesConfig.Formatting.IdDisplay idDisplay() {
			return new N_FORMATTING_ID_DISPLAY();
		}
		@Override
		public Set<String> permanentArguments() {
			return support.stringSet(LanguagePaths.FORMATTING_PERMANENT_ARGUMENTS);
		}
		@Override
		public MessagesConfig.Formatting.PermanentDisplay permanentDisplay() {
			return new N_FORMATTING_PERMANENT_DISPLAY();
		}
		@Override
		public String noTimeRemainingDisplay() {
			return support.string(LanguagePaths.FORMATTING_NO_TIME_REMAINING_DISPLAY);
		}
		@Override
		public MessagesConfig.Formatting.VictimDisplay victimDisplay() {
			return new N_FORMATTING_VICTIM_DISPLAY();
		}
		@Override
		public Set<String> consoleArguments() {
			return support.stringSet(LanguagePaths.FORMATTING_CONSOLE_ARGUMENTS);
		}
		@Override
		public String consoleDisplay() {
			return support.string(LanguagePaths.FORMATTING_CONSOLE_DISPLAY);
		}
		@Override
		public String globalScopeDisplay() {
			return support.string(LanguagePaths.FORMATTING_GLOBAL_SCOPE_DISPLAY);
		}
		@Override
		public Map<PunishmentType, String> punishmentTypeDisplay() {
			return support.punishmentTypeMap(LanguagePaths.FORMATTING_PUNISHMENT_TYPE_DISPLAY);
		}
		@Override
		public Map<PunishmentType, String> punishmentTypeVerbDisplay() {
			return support.punishmentTypeMap(LanguagePaths.FORMATTING_PUNISHMENT_TYPE_VERB_DISPLAY);
		}
		@Override
		public MessagesConfig.Formatting.PunishmentExpiredDisplay punishmentExpiredDisplay() {
			return new N_FORMATTING_PUNISHMENT_EXPIRED_DISPLAY();
		}
		@Override
		public MessagesConfig.Formatting.Silence silence() {
			return new N_FORMATTING_SILENCE();
		}
		@Override
		public MessagesConfig.Formatting.TrackDisplay trackDisplay() {
			return new N_FORMATTING_TRACK_DISPLAY();
		}
	}

	private final class N_FORMATTING_ID_DISPLAY implements MessagesConfig.Formatting.IdDisplay {
		@Override
		public IdAlgorithm scramblingAlgorithm() {
			return support.idAlgorithm(LanguagePaths.FORMATTING_ID_DISPLAY_SCRAMBLING_ALGORITHM);
		}
		@Override
		public int numberOfAlgorithmRuns() {
			return support.integer(LanguagePaths.FORMATTING_ID_DISPLAY_NUMBER_OF_ALGORITHM_RUNS);
		}
		@Override
		public int base() {
			return support.integer(LanguagePaths.FORMATTING_ID_DISPLAY_BASE);
		}
		@Override
		public boolean capitalizeLettersInDisplay() {
			return support.bool(LanguagePaths.FORMATTING_ID_DISPLAY_CAPITALIZE_LETTERS_IN_DISPLAY);
		}
	}

	private final class N_FORMATTING_PERMANENT_DISPLAY implements MessagesConfig.Formatting.PermanentDisplay {
		@Override
		public String duration() {
			return support.string(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_DURATION);
		}
		@Override
		public String relative() {
			return support.string(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_RELATIVE);
		}
		@Override
		public String absolute() {
			return support.string(LanguagePaths.FORMATTING_PERMANENT_DISPLAY_ABSOLUTE);
		}
	}

	private final class N_FORMATTING_VICTIM_DISPLAY implements MessagesConfig.Formatting.VictimDisplay {
		@Override
		public boolean censorIpAddresses() {
			return support.bool(LanguagePaths.FORMATTING_VICTIM_DISPLAY_CENSOR_IP_ADDRESSES);
		}
		@Override
		public String censoredIpAddress() {
			return support.string(LanguagePaths.FORMATTING_VICTIM_DISPLAY_CENSORED_IP_ADDRESS);
		}
		@Override
		public String playerNameUnknown() {
			return support.string(LanguagePaths.FORMATTING_VICTIM_DISPLAY_PLAYER_NAME_UNKNOWN);
		}
	}

	private final class N_FORMATTING_PUNISHMENT_EXPIRED_DISPLAY implements MessagesConfig.Formatting.PunishmentExpiredDisplay {
		@Override
		public Component notExpired() {
			return support.component(LanguagePaths.FORMATTING_PUNISHMENT_EXPIRED_DISPLAY_NOT_EXPIRED);
		}
		@Override
		public Component expired() {
			return support.component(LanguagePaths.FORMATTING_PUNISHMENT_EXPIRED_DISPLAY_EXPIRED);
		}
	}

	private final class N_FORMATTING_SILENCE implements MessagesConfig.Formatting.Silence {
		@Override
		public Component silent() {
			return support.component(LanguagePaths.FORMATTING_SILENCE_SILENT);
		}
		@Override
		public Component notSilent() {
			return support.component(LanguagePaths.FORMATTING_SILENCE_NOT_SILENT);
		}
	}

	private final class N_FORMATTING_TRACK_DISPLAY implements MessagesConfig.Formatting.TrackDisplay {
		@Override
		public String noTrack() {
			return support.string(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK);
		}
		@Override
		public String noTrackId() {
			return support.string(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK_ID);
		}
		@Override
		public String noTrackNamespace() {
			return support.string(LanguagePaths.FORMATTING_TRACK_DISPLAY_NO_TRACK_NAMESPACE);
		}
		@Override
		public Map<String, String> trackDisplayNames() {
			return support.stringMap(LanguagePaths.FORMATTING_TRACK_DISPLAY_TRACK_DISPLAY_NAMES);
		}
	}

	private final class N_ADDITIONS implements AdditionsSection {
		@Override
		public AdditionsSection.BanAddition bans() {
			return new N_ADDITIONS_BANS();
		}
		@Override
		public AdditionsSection.MuteAddition mutes() {
			return new N_ADDITIONS_MUTES();
		}
		@Override
		public AdditionsSection.WarnAddition warns() {
			return new N_ADDITIONS_WARNS();
		}
		@Override
		public AdditionsSection.KickAddition kicks() {
			return new N_ADDITIONS_KICKS();
		}
	}

	private final class N_ADDITIONS_BANS implements AdditionsSection.BanAddition {
		@Override
		public VictimPermissionSection.WithDuration permission() {
			return new N_ADDITIONS_BANS_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADDITIONS_BANS_USAGE);
		}
		@Override
		public ComponentText exempted() {
			return support.text(LanguagePaths.ADDITIONS_BANS_EXEMPTED);
		}
		@Override
		public ComponentText conflicting() {
			return support.text(LanguagePaths.ADDITIONS_BANS_CONFLICTING);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.ADDITIONS_BANS_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.ADDITIONS_BANS_SUCCESS_NOTIFICATION);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ADDITIONS_BANS_LAYOUT);
		}
	}

	private final class N_ADDITIONS_BANS_PERMISSION implements VictimPermissionSection.WithDuration {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.ADDITIONS_BANS_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.ADDITIONS_BANS_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.ADDITIONS_BANS_PERMISSION_BOTH);
		}
		@Override
		public ComponentText duration() {
			return support.text(LanguagePaths.ADDITIONS_BANS_PERMISSION_DURATION);
		}
	}

	private final class N_ADDITIONS_MUTES implements AdditionsSection.MuteAddition {
		@Override
		public VictimPermissionSection.WithDuration permission() {
			return new N_ADDITIONS_MUTES_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADDITIONS_MUTES_USAGE);
		}
		@Override
		public ComponentText exempted() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_EXEMPTED);
		}
		@Override
		public ComponentText conflicting() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_CONFLICTING);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_SUCCESS_NOTIFICATION);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_LAYOUT);
		}
	}

	private final class N_ADDITIONS_MUTES_PERMISSION implements VictimPermissionSection.WithDuration {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.ADDITIONS_MUTES_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.ADDITIONS_MUTES_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.ADDITIONS_MUTES_PERMISSION_BOTH);
		}
		@Override
		public ComponentText duration() {
			return support.text(LanguagePaths.ADDITIONS_MUTES_PERMISSION_DURATION);
		}
	}

	private final class N_ADDITIONS_WARNS implements AdditionsSection.WarnAddition {
		@Override
		public VictimPermissionSection.WithDuration permission() {
			return new N_ADDITIONS_WARNS_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADDITIONS_WARNS_USAGE);
		}
		@Override
		public ComponentText exempted() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_EXEMPTED);
		}
		@Override
		public ComponentText conflicting() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_CONFLICTING);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_SUCCESS_NOTIFICATION);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_LAYOUT);
		}
	}

	private final class N_ADDITIONS_WARNS_PERMISSION implements VictimPermissionSection.WithDuration {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.ADDITIONS_WARNS_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.ADDITIONS_WARNS_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.ADDITIONS_WARNS_PERMISSION_BOTH);
		}
		@Override
		public ComponentText duration() {
			return support.text(LanguagePaths.ADDITIONS_WARNS_PERMISSION_DURATION);
		}
	}

	private final class N_ADDITIONS_KICKS implements AdditionsSection.KickAddition {
		@Override
		public VictimPermissionSection permission() {
			return new N_ADDITIONS_KICKS_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ADDITIONS_KICKS_USAGE);
		}
		@Override
		public ComponentText exempted() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_EXEMPTED);
		}
		@Override
		public ComponentText conflicting() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_CONFLICTING);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_SUCCESS_NOTIFICATION);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_LAYOUT);
		}
		@Override
		public ComponentText mustBeOnline() {
			return support.text(LanguagePaths.ADDITIONS_KICKS_MUST_BE_ONLINE);
		}
	}

	private final class N_ADDITIONS_KICKS_PERMISSION implements VictimPermissionSection {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.ADDITIONS_KICKS_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.ADDITIONS_KICKS_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.ADDITIONS_KICKS_PERMISSION_BOTH);
		}
	}

	private final class N_REMOVALS implements RemovalsSection {
		@Override
		public RemovalsSection.BanRemoval bans() {
			return new N_REMOVALS_BANS();
		}
		@Override
		public RemovalsSection.MuteRemoval mutes() {
			return new N_REMOVALS_MUTES();
		}
		@Override
		public RemovalsSection.WarnRemoval warns() {
			return new N_REMOVALS_WARNS();
		}
	}

	private final class N_REMOVALS_BANS implements RemovalsSection.BanRemoval {
		@Override
		public VictimPermissionSection permission() {
			return new N_REMOVALS_BANS_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.REMOVALS_BANS_USAGE);
		}
		@Override
		public ComponentText notFound() {
			return support.text(LanguagePaths.REMOVALS_BANS_NOT_FOUND);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.REMOVALS_BANS_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.REMOVALS_BANS_SUCCESS_NOTIFICATION);
		}
	}

	private final class N_REMOVALS_BANS_PERMISSION implements VictimPermissionSection {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.REMOVALS_BANS_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.REMOVALS_BANS_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.REMOVALS_BANS_PERMISSION_BOTH);
		}
	}

	private final class N_REMOVALS_MUTES implements RemovalsSection.MuteRemoval {
		@Override
		public VictimPermissionSection permission() {
			return new N_REMOVALS_MUTES_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.REMOVALS_MUTES_USAGE);
		}
		@Override
		public ComponentText notFound() {
			return support.text(LanguagePaths.REMOVALS_MUTES_NOT_FOUND);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.REMOVALS_MUTES_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.REMOVALS_MUTES_SUCCESS_NOTIFICATION);
		}
	}

	private final class N_REMOVALS_MUTES_PERMISSION implements VictimPermissionSection {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.REMOVALS_MUTES_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.REMOVALS_MUTES_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.REMOVALS_MUTES_PERMISSION_BOTH);
		}
	}

	private final class N_REMOVALS_WARNS implements RemovalsSection.WarnRemoval {
		@Override
		public VictimPermissionSection permission() {
			return new N_REMOVALS_WARNS_PERMISSION();
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.REMOVALS_WARNS_USAGE);
		}
		@Override
		public ComponentText notFound() {
			return support.text(LanguagePaths.REMOVALS_WARNS_NOT_FOUND);
		}
		@Override
		public ComponentText successMessage() {
			return support.text(LanguagePaths.REMOVALS_WARNS_SUCCESS_MESSAGE);
		}
		@Override
		public ComponentText successNotification() {
			return support.text(LanguagePaths.REMOVALS_WARNS_SUCCESS_NOTIFICATION);
		}
		@Override
		public ComponentText notANumber() {
			return support.text(LanguagePaths.REMOVALS_WARNS_NOT_A_NUMBER);
		}
	}

	private final class N_REMOVALS_WARNS_PERMISSION implements VictimPermissionSection {
		@Override
		public Component uuid() {
			return support.component(LanguagePaths.REMOVALS_WARNS_PERMISSION_UUID);
		}
		@Override
		public Component ipAddress() {
			return support.component(LanguagePaths.REMOVALS_WARNS_PERMISSION_IP_ADDRESS);
		}
		@Override
		public Component both() {
			return support.component(LanguagePaths.REMOVALS_WARNS_PERMISSION_BOTH);
		}
	}

	private final class N_LISTS implements ListSection {
		@Override
		public ListSection.BanList banList() {
			return new N_LISTS_BAN_LIST();
		}
		@Override
		public ListSection.MuteList muteList() {
			return new N_LISTS_MUTE_LIST();
		}
		@Override
		public ListSection.History history() {
			return new N_LISTS_HISTORY();
		}
		@Override
		public ListSection.Warns warns() {
			return new N_LISTS_WARNS();
		}
		@Override
		public ListSection.Blame blame() {
			return new N_LISTS_BLAME();
		}
	}

	private final class N_LISTS_BAN_LIST implements ListSection.BanList {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.LISTS_BAN_LIST_USAGE);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.LISTS_BAN_LIST_PER_PAGE);
		}
		@Override
		public ComponentText noPages() {
			return support.text(LanguagePaths.LISTS_BAN_LIST_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.LISTS_BAN_LIST_MAX_PAGES);
		}
		@Override
		public Component permissionCommand() {
			return support.component(LanguagePaths.LISTS_BAN_LIST_PERMISSION_COMMAND);
		}
		@Override
		public ComponentText layoutHeader() {
			return support.text(LanguagePaths.LISTS_BAN_LIST_LAYOUT_HEADER);
		}
		@Override
		public ComponentText layoutBody() {
			return support.text(LanguagePaths.LISTS_BAN_LIST_LAYOUT_BODY);
		}
		@Override
		public ComponentText layoutFooter() {
			return support.text(LanguagePaths.LISTS_BAN_LIST_LAYOUT_FOOTER);
		}
	}

	private final class N_LISTS_MUTE_LIST implements ListSection.MuteList {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.LISTS_MUTE_LIST_USAGE);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.LISTS_MUTE_LIST_PER_PAGE);
		}
		@Override
		public ComponentText noPages() {
			return support.text(LanguagePaths.LISTS_MUTE_LIST_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.LISTS_MUTE_LIST_MAX_PAGES);
		}
		@Override
		public Component permissionCommand() {
			return support.component(LanguagePaths.LISTS_MUTE_LIST_PERMISSION_COMMAND);
		}
		@Override
		public ComponentText layoutHeader() {
			return support.text(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_HEADER);
		}
		@Override
		public ComponentText layoutBody() {
			return support.text(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_BODY);
		}
		@Override
		public ComponentText layoutFooter() {
			return support.text(LanguagePaths.LISTS_MUTE_LIST_LAYOUT_FOOTER);
		}
	}

	private final class N_LISTS_HISTORY implements ListSection.History {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.LISTS_HISTORY_USAGE);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.LISTS_HISTORY_PER_PAGE);
		}
		@Override
		public ComponentText noPages() {
			return support.text(LanguagePaths.LISTS_HISTORY_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.LISTS_HISTORY_MAX_PAGES);
		}
		@Override
		public Component permissionCommand() {
			return support.component(LanguagePaths.LISTS_HISTORY_PERMISSION_COMMAND);
		}
		@Override
		public ComponentText layoutHeader() {
			return support.text(LanguagePaths.LISTS_HISTORY_LAYOUT_HEADER);
		}
		@Override
		public ComponentText layoutBody() {
			return support.text(LanguagePaths.LISTS_HISTORY_LAYOUT_BODY);
		}
		@Override
		public ComponentText layoutFooter() {
			return support.text(LanguagePaths.LISTS_HISTORY_LAYOUT_FOOTER);
		}
	}

	private final class N_LISTS_WARNS implements ListSection.Warns {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.LISTS_WARNS_USAGE);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.LISTS_WARNS_PER_PAGE);
		}
		@Override
		public ComponentText noPages() {
			return support.text(LanguagePaths.LISTS_WARNS_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.LISTS_WARNS_MAX_PAGES);
		}
		@Override
		public Component permissionCommand() {
			return support.component(LanguagePaths.LISTS_WARNS_PERMISSION_COMMAND);
		}
		@Override
		public ComponentText layoutHeader() {
			return support.text(LanguagePaths.LISTS_WARNS_LAYOUT_HEADER);
		}
		@Override
		public ComponentText layoutBody() {
			return support.text(LanguagePaths.LISTS_WARNS_LAYOUT_BODY);
		}
		@Override
		public ComponentText layoutFooter() {
			return support.text(LanguagePaths.LISTS_WARNS_LAYOUT_FOOTER);
		}
	}

	private final class N_LISTS_BLAME implements ListSection.Blame {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.LISTS_BLAME_USAGE);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.LISTS_BLAME_PER_PAGE);
		}
		@Override
		public ComponentText noPages() {
			return support.text(LanguagePaths.LISTS_BLAME_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.LISTS_BLAME_MAX_PAGES);
		}
		@Override
		public Component permissionCommand() {
			return support.component(LanguagePaths.LISTS_BLAME_PERMISSION_COMMAND);
		}
		@Override
		public ComponentText layoutHeader() {
			return support.text(LanguagePaths.LISTS_BLAME_LAYOUT_HEADER);
		}
		@Override
		public ComponentText layoutBody() {
			return support.text(LanguagePaths.LISTS_BLAME_LAYOUT_BODY);
		}
		@Override
		public ComponentText layoutFooter() {
			return support.text(LanguagePaths.LISTS_BLAME_LAYOUT_FOOTER);
		}
	}

	private final class N_MISC implements MessagesConfig.Misc {
		@Override
		public Component unknownError() {
			return support.component(LanguagePaths.MISC_UNKNOWN_ERROR);
		}
		@Override
		public Component syncDenialMessage() {
			return support.component(LanguagePaths.MISC_SYNC_CHAT_DENIAL_MESSAGE);
		}
		@Override
		public Component connectionLimitDenial() {
			return support.component(LanguagePaths.ENFORCEMENT_CONNECTION_LIMIT);
		}
		@Override
		public MessagesConfig.Misc.Time time() {
			return new N_MISC_TIME();
		}
	}

	private final class N_MISC_TIME implements MessagesConfig.Misc.Time {
		@Override
		public Map<ChronoUnit, String> fragments() {
			return support.chronoMap(LanguagePaths.MISC_TIME_FRAGMENTS);
		}
		@Override
		public String fallbackSeconds() {
			return support.string(LanguagePaths.MISC_TIME_FALLBACK_SECONDS);
		}
		@Override
		public boolean useComma() {
			return support.bool(LanguagePaths.MISC_TIME_GRAMMAR_COMMA);
		}
		@Override
		public String and() {
			return support.string(LanguagePaths.MISC_TIME_GRAMMAR_AND);
		}
	}

	private final class N_ALTS implements AltsSection {
		@Override
		public AltsSection.Command command() {
			return new N_ALTS_COMMAND();
		}
		@Override
		public AltsSection.AutoShow autoShow() {
			return new N_ALTS_AUTO_SHOW();
		}
		@Override
		public AltsSection.Formatting formatting() {
			return new N_ALTS_FORMATTING();
		}
	}

	private final class N_ALTS_COMMAND implements AltsSection.Command {
		@Override
		public ComponentText header() {
			return support.text(LanguagePaths.ALTS_COMMAND_HEADER);
		}
		@Override
		public Component separator() {
			return support.component(LanguagePaths.ALTS_COMMAND_SEPARATOR);
		}
		@Override
		public ComponentText footer() {
			return support.text(LanguagePaths.ALTS_COMMAND_FOOTER);
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ALTS_COMMAND_USAGE);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.ALTS_COMMAND_PERMISSION);
		}
		@Override
		public ComponentText noneFound() {
			return support.text(LanguagePaths.ALTS_COMMAND_NONE_FOUND);
		}
		@Override
		public boolean oldestFirst() {
			return support.bool(LanguagePaths.ALTS_COMMAND_OLDEST_FIRST);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.ALTS_COMMAND_PER_PAGE);
		}
	}

	private final class N_ALTS_AUTO_SHOW implements AltsSection.AutoShow {
		@Override
		public ComponentText header() {
			return support.text(LanguagePaths.ALTS_AUTO_SHOW_HEADER);
		}
		@Override
		public Component separator() {
			return support.component(LanguagePaths.ALTS_AUTO_SHOW_SEPARATOR);
		}
		@Override
		public ComponentText footer() {
			return support.text(LanguagePaths.ALTS_AUTO_SHOW_FOOTER);
		}
		@Override
		public boolean oldestFirst() {
			return support.bool(LanguagePaths.ALTS_AUTO_SHOW_OLDEST_FIRST);
		}
		@Override
		public int limit() {
			return support.integer(LanguagePaths.ALTS_AUTO_SHOW_LIMIT);
		}
	}

	private final class N_ALTS_FORMATTING implements AltsSection.Formatting {
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ALTS_FORMATTING_LAYOUT);
		}
		@Override
		public Component normal() {
			return support.component(LanguagePaths.ALTS_FORMATTING_NORMAL);
		}
		@Override
		public Component strict() {
			return support.component(LanguagePaths.ALTS_FORMATTING_STRICT);
		}
		@Override
		public AltsSection.Formatting.NameDisplay nameDisplay() {
			return new N_ALTS_FORMATTING_NAME_DISPLAY();
		}
	}

	private final class N_ALTS_FORMATTING_NAME_DISPLAY implements AltsSection.Formatting.NameDisplay {
		@Override
		public ComponentText banned() {
			return support.text(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_BANNED);
		}
		@Override
		public ComponentText muted() {
			return support.text(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_MUTED);
		}
		@Override
		public ComponentText notPunished() {
			return support.text(LanguagePaths.ALTS_FORMATTING_NAME_DISPLAY_NOT_PUNISHED);
		}
	}

	private final class N_ACCOUNT_HISTORY implements AccountHistorySection {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_USAGE);
		}
		@Override
		public AccountHistorySection.Delete delete() {
			return new N_ACCOUNT_HISTORY_DELETE();
		}
		@Override
		public AccountHistorySection.Listing listing() {
			return new N_ACCOUNT_HISTORY_LISTING();
		}
	}

	private final class N_ACCOUNT_HISTORY_DELETE implements AccountHistorySection.Delete {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_DELETE_USAGE);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_DELETE_PERMISSION);
		}
		@Override
		public ComponentText noSuchAccount() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_DELETE_NO_SUCH_ACCOUNT);
		}
		@Override
		public ComponentText success() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_DELETE_SUCCESS);
		}
	}

	private final class N_ACCOUNT_HISTORY_LISTING implements AccountHistorySection.Listing {
		@Override
		public ComponentText header() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_LISTING_HEADER);
		}
		@Override
		public Component separator() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_LISTING_SEPARATOR);
		}
		@Override
		public ComponentText footer() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_LISTING_FOOTER);
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_LISTING_USAGE);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.ACCOUNT_HISTORY_LISTING_PERMISSION);
		}
		@Override
		public ComponentText noneFound() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_LISTING_NONE_FOUND);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.ACCOUNT_HISTORY_LISTING_LAYOUT);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.ACCOUNT_HISTORY_LISTING_PER_PAGE);
		}
	}

	private final class N_IP_RECORDS implements MessagesConfig.IpRecordsSection {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.IP_RECORDS_USAGE);
		}
		@Override
		public ComponentText notAnAddress() {
			return support.text(LanguagePaths.IP_RECORDS_NOT_AN_ADDRESS);
		}
		@Override
		public MessagesConfig.IpRecordsSection.Purge purge() {
			return new N_IP_RECORDS_PURGE();
		}
		@Override
		public MessagesConfig.IpRecordsSection.Whitelist whitelist() {
			return new N_IP_RECORDS_WHITELIST();
		}
	}

	private final class N_IP_RECORDS_PURGE implements MessagesConfig.IpRecordsSection.Purge {
		@Override
		public Component permission() {
			return support.component(LanguagePaths.IP_RECORDS_PURGE_PERMISSION);
		}
		@Override
		public ComponentText success() {
			return support.text(LanguagePaths.IP_RECORDS_PURGE_SUCCESS);
		}
	}

	private final class N_IP_RECORDS_WHITELIST implements MessagesConfig.IpRecordsSection.Whitelist {
		@Override
		public Component notEnabled() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_NOT_ENABLED);
		}
		@Override
		public Component usage() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_USAGE);
		}
		@Override
		public MessagesConfig.IpRecordsSection.Whitelist.Add add() {
			return new N_IP_RECORDS_WHITELIST_ADD();
		}
		@Override
		public MessagesConfig.IpRecordsSection.Whitelist.Remove remove() {
			return new N_IP_RECORDS_WHITELIST_REMOVE();
		}
		@Override
		public MessagesConfig.IpRecordsSection.Whitelist.List list() {
			return new N_IP_RECORDS_WHITELIST_LIST();
		}
	}

	private final class N_IP_RECORDS_WHITELIST_ADD implements MessagesConfig.IpRecordsSection.Whitelist.Add {
		@Override
		public ComponentText success() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_ADD_SUCCESS);
		}
		@Override
		public ComponentText failed() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_ADD_FAILED);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_ADD_PERMISSION);
		}
	}

	private final class N_IP_RECORDS_WHITELIST_REMOVE implements MessagesConfig.IpRecordsSection.Whitelist.Remove {
		@Override
		public ComponentText success() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_SUCCESS);
		}
		@Override
		public ComponentText failed() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_FAILED);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_REMOVE_PERMISSION);
		}
	}

	private final class N_IP_RECORDS_WHITELIST_LIST implements MessagesConfig.IpRecordsSection.Whitelist.List {
		@Override
		public Component usage() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_LIST_USAGE);
		}
		@Override
		public Component permission() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_LIST_PERMISSION);
		}
		@Override
		public Component noPages() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_LIST_NO_PAGES);
		}
		@Override
		public ComponentText maxPages() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_LIST_MAX_PAGES);
		}
		@Override
		public int perPage() {
			return support.integer(LanguagePaths.IP_RECORDS_WHITELIST_LIST_PER_PAGE);
		}
		@Override
		public AddressWhitelistListLayout layout() {
			return new N_IP_RECORDS_WHITELIST_LIST_LAYOUT();
		}
	}

	private final class N_IP_RECORDS_WHITELIST_LIST_LAYOUT implements AddressWhitelistListLayout {
		@Override
		public ComponentText header() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_HEADER);
		}
		@Override
		public Component separator() {
			return support.component(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_SEPARATOR);
		}
		@Override
		public ComponentText footer() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_FOOTER);
		}
		@Override
		public ComponentText layout() {
			return support.text(LanguagePaths.IP_RECORDS_WHITELIST_LIST_LAYOUT_LAYOUT);
		}
	}

}
