package space.arim.libertybans.env.spigot;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

final class ComponentMessages {

	private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

	private ComponentMessages() {}

	static String toPlatformText(Component message) {
		if (message == null) {
			return "";
		}
		try {
			return MINI_MESSAGE.serialize(message);
		} catch (RuntimeException ex) {
			return LegacyComponentSerializer.legacySection().serialize(message);
		}
	}
}
