/*
 * LibertyBans
 * Copyright © 2026 Anand Beh
 *
 * LibertyBans is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * LibertyBans is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with LibertyBans. If not, see <https://www.gnu.org/licenses/>
 * and navigate to version 3 of the GNU Affero General Public License.
 */

package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.configlang.bukkit.config.ConfigFile;
import com.oxipro.cmu.eventnotifier.EventNotifier;
import com.oxipro.cmu.eventnotifier.api.EventChannelDefaults;
import com.oxipro.cmu.eventnotifier.api.IEventNotifier;
import com.oxipro.cmu.platformsupport.api.IPlatformSupport;
import com.oxipro.cmu.platformsupport.entrypoint.PlatformSupportEntryPoint;
import jakarta.inject.Singleton;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import space.arim.libertybans.api.PunishmentType;
import space.arim.api.env.AudienceRepresenter;
import space.arim.api.env.PlatformHandle;
import space.arim.api.env.bukkit.BukkitAudienceRepresenter;
import space.arim.api.env.bukkit.BukkitPlatformHandle;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.libertybans.core.configlang.ConfigFileFactory;
import space.arim.libertybans.core.env.EnvEnforcer;
import space.arim.libertybans.core.env.EnvMessageChannel;
import space.arim.libertybans.core.env.EnvServerNameDetection;
import space.arim.libertybans.core.env.EnvUserResolver;
import space.arim.libertybans.core.env.Environment;
import space.arim.libertybans.core.importing.PlatformImportSource;
import space.arim.libertybans.core.selector.cache.AlwaysAvailableMuteCache;
import space.arim.libertybans.core.selector.cache.MuteCache;
import space.arim.morepaperlib.MorePaperLib;
import space.arim.morepaperlib.adventure.MorePaperLibAdventure;

public class SpigotBindModule {

	@Singleton
	public PlatformHandle handle(JavaPlugin plugin) {
		return BukkitPlatformHandle.create(plugin);
	}

	public MuteCache muteCache(AlwaysAvailableMuteCache muteCache) {
		return muteCache;
	}

	public AudienceRepresenter<CommandSender> audienceRepresenter() {
		return new BukkitAudienceRepresenter();
	}

	public Environment environment(SpigotEnv env) {
		return env;
	}

	public EnvEnforcer<?> enforcer(SpigotEnforcer enforcer) {
		return enforcer;
	}

	public EnvUserResolver resolver(SpigotUserResolver resolver) {
		return resolver;
	}

	public EnvMessageChannel<?> messageChannel(SpigotMessageChannel messageChannel) {
		return messageChannel;
	}

	@Singleton
	public CommandMapHelper commandMapHelper(SimpleCommandMapHelper scmh) {
		return new CachingCommandMapHelper(scmh);
	}

	@Singleton
	public MorePaperLib morePaperLib(JavaPlugin plugin) {
		return new MorePaperLib(plugin);
	}

	@Singleton
	public MorePaperLibAdventure morePaperLibAdventure(MorePaperLib morePaperLib) {
		return new MorePaperLibAdventure(morePaperLib);
	}

	public EnvServerNameDetection serverNameDetection() {
		return (scopeManager) -> {};
	}

	public PlatformImportSource platformImportSource(BukkitImportSource importSource) {
		return importSource;
	}

	public Adventure5Compat adventure5Compat(DynamicAdventure5Compat adventure5Compat) {
		return adventure5Compat;
	}

	public ConfigFileFactory configFileFactory(BukkitConfigFileFactory factory) {
		return factory;
	}

	@Singleton
	public IPlatformSupport platformSupport(JavaPlugin plugin) {
		try {
			if (org.bukkit.Bukkit.getServer() == null) {
				return new NoOpPlatformSupport();
			}
			return new PlatformSupportEntryPoint(plugin, true).getPlatformSupport();
		} catch (RuntimeException ex) {
			return new NoOpPlatformSupport();
		}
	}

	@Singleton
	public IEventNotifier eventNotifier(JavaPlugin plugin, IPlatformSupport platformSupport,
										space.arim.libertybans.core.configlang.language.LanguageService languageService) {
		if (org.bukkit.Bukkit.getServer() == null) {
			return new NoOpEventNotifier();
		}
		ConfigFile notifications = new ConfigFile(plugin, "event-notifications.yml");
		for (PunishmentType type : PunishmentType.values()) {
			String punishKey = "libertybans.punish." + type.name().toLowerCase();
			String pardonKey = "libertybans.pardon." + type.name().toLowerCase();
			EventChannelDefaults.addChatOnly(notifications, punishKey, true, "ENTITY_EXPERIENCE_ORB_PICKUP", 1.0D);
			EventChannelDefaults.addChatOnly(notifications, pardonKey, false, "ENTITY_EXPERIENCE_ORB_PICKUP", 1.0D);
		}
		EventChannelDefaults.addChatOnly(notifications, "libertybans.enforce.ban", true, "ENTITY_EXPERIENCE_ORB_PICKUP", 1.0D);
		EventChannelDefaults.addChatOnly(notifications, "libertybans.enforce.mute", true, "ENTITY_EXPERIENCE_ORB_PICKUP", 1.0D);
		EventChannelDefaults.addChatOnly(notifications, "libertybans.enforce.connection-limit", true, "ENTITY_EXPERIENCE_ORB_PICKUP", 1.0D);
		notifications.get().options().copyDefaults(true);
		notifications.save();
		return new EventNotifier(plugin, notifications, platformSupport, new BukkitSoundSupport(), languageService);
	}

	public space.arim.libertybans.core.event.PunishmentNotifier punishmentNotifier(SpigotPunishmentNotifier notifier) {
		return notifier;
	}
}
