package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;
import space.arim.libertybans.core.configlang.ConfigFileFactory;

public final class English {

	private English() {}

	public static ILanguage create(ConfigFileFactory files) {
		IConfigFile config = files.open("languages/en_US.yml");
		LanguageDefaults.apply(config);
		files.persist(config);
		return files.language(config);
	}
}
