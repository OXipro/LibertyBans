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

package space.arim.libertybans.core.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import space.arim.libertybans.core.configlang.ConfigFileFactory;
import space.arim.libertybans.core.configlang.ConfigLangView;
import space.arim.libertybans.core.configlang.StandaloneConfigFileFactory;
import space.arim.libertybans.core.configlang.ViewOptions;
import space.arim.omnibus.util.ThisClass;

import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public final class ConfigHolder<C> {

	private final Class<C> configClass;
	private final ViewOptions options;
	private final ConfigFileFactory files;
	
	private volatile C instance;

	private static final Logger logger = LoggerFactory.getLogger(ThisClass.get());

	public ConfigHolder(Class<C> configClass, ViewOptions options) {
		this(configClass, options, new StandaloneConfigFileFactory(Path.of(".")));
	}

	public ConfigHolder(Class<C> configClass, ViewOptions options, ConfigFileFactory files) {
		this.configClass = Objects.requireNonNull(configClass, "configClass");
		this.options = Objects.requireNonNull(options, "options");
		this.files = Objects.requireNonNull(files, "files");
	}

	public Class<C> getConfigClass() {
		return configClass;
	}

	public C getConfigData() {
		return instance;
	}

	public CompletableFuture<ConfigResult> reload(Path path) {
		return CompletableFuture.supplyAsync(() -> {
			try {
				boolean existed = path.toFile().exists();
				var file = files.openFile(path);
				ConfigLangView.seedDefaults(configClass, file);
				files.persist(file);
				this.instance = ConfigLangView.create(configClass, file, options);
				return existed ? ConfigResult.SUCCESS_LOADED : ConfigResult.SUCCESS_WITH_DEFAULTS;
			} catch (RuntimeException ex) {
				logger.warn("Encountered error while reloading the configuration", ex);
				return ConfigResult.IO_ERROR;
			}
		});
	}
}
