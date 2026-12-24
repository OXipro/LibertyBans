package space.arim.libertybans.core.configlang.language;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.platformsupport.text.MixedTextParser;
import net.kyori.adventure.text.Component;
import space.arim.api.jsonchat.adventure.util.Adventure5Compat;
import space.arim.api.jsonchat.adventure.util.ComponentText;
import space.arim.libertybans.api.PunishmentType;
import space.arim.libertybans.core.config.displayid.IdAlgorithm;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

final class LanguageSupport {

	private final ILanguage language;
	private final Adventure5Compat adventure5Compat;
	private final MixedTextParser parser = MixedTextParser.INSTANCE;

	LanguageSupport(ILanguage language, Adventure5Compat adventure5Compat) {
		this.language = language;
		this.adventure5Compat = adventure5Compat;
	}

	String string(String path) {
		return language.getMessage(path);
	}

	boolean bool(String path) {
		return language.getConfig().getBoolean(path);
	}

	int integer(String path) {
		return language.getConfig().getInt(path);
	}

	Component component(String path) {
		List<String> lines = language.getMessageAsList(path);
		if (lines.size() <= 1) {
			return parser.parse(language.getMessage(path));
		}
		List<Component> parts = new ArrayList<>(lines.size() * 2);
		for (String line : lines) {
			if (!parts.isEmpty()) {
				parts.add(Component.newline());
			}
			parts.add(parser.parse(line));
		}
		return Component.empty().children(parts);
	}

	ComponentText text(String path) {
		return ComponentText.create(component(path), adventure5Compat);
	}

	Set<String> stringSet(String path) {
		return Set.copyOf(new LinkedHashSet<>(language.getMessageAsList(path)));
	}

	Map<String, String> stringMap(String path) {
		Object raw = language.getConfig().getValue(path);
		Map<String, String> result = new LinkedHashMap<>();
		if (raw instanceof Map<?, ?> map) {
			for (Map.Entry<?, ?> entry : map.entrySet()) {
				result.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
			}
		}
		return Map.copyOf(result);
	}

	Map<PunishmentType, String> punishmentTypeMap(String path) {
		Map<PunishmentType, String> result = new EnumMap<>(PunishmentType.class);
		for (Map.Entry<String, String> entry : stringMap(path).entrySet()) {
			result.put(PunishmentType.valueOf(entry.getKey().toUpperCase(Locale.ROOT)), entry.getValue());
		}
		return Map.copyOf(result);
	}

	Map<ChronoUnit, String> chronoMap(String path) {
		Map<ChronoUnit, String> result = new EnumMap<>(ChronoUnit.class);
		for (Map.Entry<String, String> entry : stringMap(path).entrySet()) {
			result.put(ChronoUnit.valueOf(entry.getKey().toUpperCase(Locale.ROOT)), entry.getValue());
		}
		return Map.copyOf(result);
	}

	IdAlgorithm idAlgorithm(String path) {
		return IdAlgorithm.valueOf(string(path).toUpperCase(Locale.ROOT));
	}

	IConfigFile config() {
		return language.getConfig();
	}
}
