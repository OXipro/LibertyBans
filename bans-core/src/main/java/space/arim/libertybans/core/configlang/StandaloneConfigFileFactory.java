package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.configlang.standalone.config.ConfigFile;
import com.oxipro.cmu.configlang.standalone.language.Language;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.inject.Singleton;

import java.nio.file.Path;

@Singleton
public final class StandaloneConfigFileFactory implements ConfigFileFactory {

	private final Path folder;

	@Inject
	public StandaloneConfigFileFactory(@Named("folder") Path folder) {
		this.folder = folder;
	}

	@Override
	public IConfigFile open(String resourcePath) {
		return new ConfigFile(
				folder.resolve(resourcePath).toFile(),
				StandaloneConfigFileFactory.class.getResourceAsStream("/" + resourcePath)
		);
	}

	@Override
	public IConfigFile openFile(Path path) {
		return new ConfigFile(path.toFile());
	}

	@Override
	public ILanguage language(IConfigFile file) {
		return new Language((ConfigFile) file);
	}

	@Override
	public void persist(IConfigFile file) {
		if (file instanceof ConfigFile standalone) {
			standalone.save(true);
		} else {
			file.save();
		}
	}
}
