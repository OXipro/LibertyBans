package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.configlang.bukkit.config.ConfigFile;
import com.oxipro.cmu.configlang.bukkit.language.Language;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.bukkit.plugin.java.JavaPlugin;
import space.arim.libertybans.core.configlang.ConfigFileFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

@Singleton
public final class BukkitConfigFileFactory implements ConfigFileFactory {

	private final JavaPlugin plugin;

	@Inject
	public BukkitConfigFileFactory(JavaPlugin plugin) {
		this.plugin = plugin;
	}

	@Override
	public IConfigFile open(String resourcePath) {
		File dest = new File(plugin.getDataFolder(), resourcePath);
		if (!dest.exists()) {
			File parent = dest.getParentFile();
			if (parent != null && !parent.exists() && !parent.mkdirs()) {
				throw new IllegalStateException("Cannot create " + parent);
			}
			try (InputStream in = plugin.getResource(resourcePath)) {
				if (in != null) {
					try (FileOutputStream out = new FileOutputStream(dest)) {
						in.transferTo(out);
					}
				} else if (!dest.createNewFile()) {
					throw new IllegalStateException("Cannot create " + dest);
				}
			} catch (IOException ex) {
				throw new IllegalStateException("Cannot create config " + resourcePath, ex);
			}
		}
		return new ConfigFile(plugin, resourcePath);
	}

	@Override
	public IConfigFile openFile(Path path) {
		Path dataFolder = plugin.getDataFolder().toPath();
		String relative = dataFolder.relativize(path).toString().replace('\\', '/');
		return new ConfigFile(plugin, relative);
	}

	@Override
	public ILanguage language(IConfigFile file) {
		return new Language((ConfigFile) file);
	}

	@Override
	public void persist(IConfigFile file) {
		if (file instanceof ConfigFile bukkit) {
			bukkit.get().options().copyDefaults(true);
		}
		file.save();
	}
}
