package space.arim.libertybans.core.config;

import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.libertybans.core.configlang.ConfigManager;
import space.arim.libertybans.core.configlang.ViewOptions;

import java.nio.file.Path;

public class StandardConfigs extends ConfigManager {

	public StandardConfigs(Path folder, ConfigOptionsProvider configOptions) {
		super(folder, Adventure5Compat.DEFAULT, () -> null);
	}

	public StandardConfigs(Path folder, Adventure5Compat adventure5Compat) {
		super(folder, adventure5Compat, () -> null);
	}

	ViewOptions getOptions() {
		return new ConfigOptionsProvider(Adventure5Compat.DEFAULT).getOptions();
	}
}
