package space.arim.libertybans.env.velocity;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.platformsupport.text.MixedTextParser;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import space.arim.libertybans.api.CompositeVictim;
import space.arim.libertybans.api.PlayerVictim;
import space.arim.libertybans.api.PunishmentType;
import space.arim.libertybans.api.Victim;
import space.arim.libertybans.api.punish.Punishment;
import space.arim.libertybans.core.configlang.ConfigFileFactory;
import space.arim.libertybans.core.configlang.language.LanguageService;
import space.arim.libertybans.core.event.PunishmentNotifier;
import space.arim.libertybans.core.event.PunishmentNotifyKeys;

import java.time.Duration;
import java.util.UUID;

@Singleton
public final class VelocityEventNotifier implements PunishmentNotifier {

	private final ProxyServer server;
	private final LanguageService languageService;
	private final IConfigFile notifications;

	@Inject
	public VelocityEventNotifier(ProxyServer server, LanguageService languageService, ConfigFileFactory files) {
		this.server = server;
		this.languageService = languageService;
		this.notifications = files.open("event-notifications.yml");
		for (PunishmentType type : PunishmentType.values()) {
			String punishKey = PunishmentNotifyKeys.punish(type);
			String pardonKey = PunishmentNotifyKeys.pardon(type);
			notifications.addDefault(punishKey + ".chat.enabled", true);
			notifications.addDefault(pardonKey + ".chat.enabled", true);
		}
		for (String enforceKey : new String[] {
				PunishmentNotifyKeys.enforceBan(),
				PunishmentNotifyKeys.enforceMute(),
				PunishmentNotifyKeys.enforceConnectionLimit()
		}) {
			notifications.addDefault(enforceKey + ".chat.enabled", true);
		}
		files.persist(notifications);
	}

	@Override
	public void notifyPunish(Punishment punishment, boolean silent) {
		notifyVictim(punishment, PunishmentNotifyKeys.punish(punishment.getType()), silent);
	}

	@Override
	public void notifyPardon(Punishment punishment, boolean silent) {
		notifyVictim(punishment, PunishmentNotifyKeys.pardon(punishment.getType()), silent);
	}

	@Override
	public void notifyEnforcement(UUID playerId, String eventKey) {
		server.getPlayer(playerId).ifPresent(player -> {
			ILanguage language = languageService.getPlayerLanguage(player.getUniqueId());
			if (notifications.getBoolean(eventKey + ".chat.enabled")) {
				player.sendMessage(parse(language.getMessage(eventKey + ".chat")));
			}
		});
	}

	private void notifyVictim(Punishment punishment, String eventKey, boolean silent) {
		UUID uuid = victimUuid(punishment.getVictim());
		if (uuid == null) {
			return;
		}
		server.getPlayer(uuid).ifPresent(player -> deliver(player, eventKey, punishment, silent));
	}

	private void deliver(Player player, String eventKey, Punishment punishment, boolean silent) {
		ILanguage language = languageService.getPlayerLanguage(player.getUniqueId());
		if (notifications.getBoolean(eventKey + ".chat.enabled")) {
			String chat = language.getMessage(eventKey + ".chat");
			player.sendMessage(parse(replace(chat, punishment, silent)));
		}
		boolean titleEnabled = notifications.getBoolean(eventKey + ".title.enabled");
		boolean subtitleEnabled = notifications.getBoolean(eventKey + ".subtitle.enabled");
		if (titleEnabled || subtitleEnabled) {
			Component title = titleEnabled ? parse(replace(language.getMessage(eventKey + ".title"), punishment, silent)) : Component.empty();
			Component subtitle = subtitleEnabled ? parse(replace(language.getMessage(eventKey + ".subtitle"), punishment, silent)) : Component.empty();
			player.showTitle(Title.title(title, subtitle, Title.Times.times(
					Duration.ofMillis(500), Duration.ofSeconds(3), Duration.ofMillis(500)
			)));
		}
		if (notifications.getBoolean(eventKey + ".actionbar.enabled")) {
			player.sendActionBar(parse(replace(language.getMessage(eventKey + ".actionbar"), punishment, silent)));
		}
	}

	private static Component parse(String text) {
		return MixedTextParser.INSTANCE.parse(text);
	}

	private static String replace(String text, Punishment punishment, boolean silent) {
		return text
				.replace("%TYPE%", punishment.getType().name())
				.replace("%REASON%", punishment.getReason())
				.replace("%ID%", Long.toString(punishment.getIdentifier()))
				.replace("%SILENT%", Boolean.toString(silent));
	}

	private static UUID victimUuid(Victim victim) {
		if (victim instanceof PlayerVictim playerVictim) {
			return playerVictim.getUUID();
		}
		if (victim instanceof CompositeVictim compositeVictim) {
			return compositeVictim.getUUID();
		}
		return null;
	}
}
