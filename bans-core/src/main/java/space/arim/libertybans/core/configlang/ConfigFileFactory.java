package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;

import java.nio.file.Path;

public interface ConfigFileFactory {

	IConfigFile open(String resourcePath);

	IConfigFile openFile(Path path);

	ILanguage language(IConfigFile file);

	void persist(IConfigFile file);
}
