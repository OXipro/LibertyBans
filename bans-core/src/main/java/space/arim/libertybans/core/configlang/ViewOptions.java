package space.arim.libertybans.core.configlang;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.ComponentSerializer;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;

public final class ViewOptions {

	private final Adventure5Compat adventure5Compat;
	private final ComponentSerializer<Component, ? extends Component, String> messageParser;

	public ViewOptions(Adventure5Compat adventure5Compat,
					   ComponentSerializer<Component, ? extends Component, String> messageParser) {
		this.adventure5Compat = adventure5Compat;
		this.messageParser = messageParser;
	}

	public Adventure5Compat adventure5Compat() {
		return adventure5Compat;
	}

	public ComponentSerializer<Component, ? extends Component, String> messageParser() {
		return messageParser;
	}
}
