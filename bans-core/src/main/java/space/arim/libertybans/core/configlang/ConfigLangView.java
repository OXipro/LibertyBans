package space.arim.libertybans.core.configlang;

import com.oxipro.cmu.configlang.api.config.IConfigFile;
import net.kyori.adventure.text.Component;
import space.arim.api.jsonchat.adventure.util.ComponentText;
import space.arim.dazzleconf.annote.ConfDefault;
import space.arim.dazzleconf.annote.ConfKey;
import space.arim.dazzleconf.annote.SubSection;
import space.arim.libertybans.core.commands.extra.DurationParser;
import space.arim.libertybans.core.config.DateTimeFormatterWithPattern;
import space.arim.libertybans.core.config.ParsedDuration;
import space.arim.libertybans.core.scope.ConfiguredScope;
import space.arim.libertybans.core.scope.ScopeParsing;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.net.URI;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class ConfigLangView {

	private ConfigLangView() {}

	@SuppressWarnings("unchecked")
	public static <T> T create(Class<T> type, IConfigFile file, ViewOptions options) {
		return (T) Proxy.newProxyInstance(
				type.getClassLoader(),
				new Class<?>[] {type},
				new Handler(type, file, "", options)
		);
	}

	public static void seedDefaults(Class<?> type, IConfigFile file) {
		seedDefaults(type, file, "");
	}

	private static void seedDefaults(Class<?> type, IConfigFile file, String prefix) {
		for (Method method : type.getMethods()) {
			if (method.getDeclaringClass() == Object.class
					|| method.isDefault()
					|| method.getParameterCount() != 0) {
				continue;
			}
			String path = pathFor(prefix, method);
			if (isNested(method)) {
				seedDefaults(method.getReturnType(), file, path);
				continue;
			}
			Object annotationDefault = annotationDefault(method);
			if (annotationDefault != null) {
				file.addDefault(path, annotationDefault);
			}
		}
	}

	private static boolean isNested(Method method) {
		if (method.getAnnotation(SubSection.class) != null) {
			return true;
		}
		Class<?> returnType = method.getReturnType();
		return returnType.isInterface()
				&& returnType.getPackageName().startsWith("space.arim.libertybans")
				&& !returnType.getName().startsWith("space.arim.libertybans.api");
	}

	private static String pathFor(String prefix, Method method) {
		ConfKey key = method.getAnnotation(ConfKey.class);
		String segment = key != null ? key.value() : kebab(method.getName());
		if (prefix == null || prefix.isEmpty()) {
			return segment;
		}
		return prefix + "." + segment;
	}

	private static String kebab(String name) {
		StringBuilder builder = new StringBuilder(name.length() + 4);
		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			if (Character.isUpperCase(c)) {
				if (i > 0) {
					builder.append('-');
				}
				builder.append(Character.toLowerCase(c));
			} else {
				builder.append(c);
			}
		}
		return builder.toString();
	}

	private static Object annotationDefault(Method method) {
		ConfDefault.DefaultString defaultString = method.getAnnotation(ConfDefault.DefaultString.class);
		if (defaultString != null) {
			return defaultString.value();
		}
		ConfDefault.DefaultStrings defaultStrings = method.getAnnotation(ConfDefault.DefaultStrings.class);
		if (defaultStrings != null) {
			return List.of(defaultStrings.value());
		}
		ConfDefault.DefaultBoolean defaultBoolean = method.getAnnotation(ConfDefault.DefaultBoolean.class);
		if (defaultBoolean != null) {
			return defaultBoolean.value();
		}
		ConfDefault.DefaultInteger defaultInteger = method.getAnnotation(ConfDefault.DefaultInteger.class);
		if (defaultInteger != null) {
			return defaultInteger.value();
		}
		ConfDefault.DefaultLong defaultLong = method.getAnnotation(ConfDefault.DefaultLong.class);
		if (defaultLong != null) {
			return defaultLong.value();
		}
		ConfDefault.DefaultDouble defaultDouble = method.getAnnotation(ConfDefault.DefaultDouble.class);
		if (defaultDouble != null) {
			return defaultDouble.value();
		}
		ConfDefault.DefaultMap defaultMap = method.getAnnotation(ConfDefault.DefaultMap.class);
		if (defaultMap != null) {
			String[] values = defaultMap.value();
			Map<String, String> map = new LinkedHashMap<>();
			for (int i = 0; i + 1 < values.length; i += 2) {
				map.put(values[i], values[i + 1]);
			}
			return map;
		}
		return null;
	}

	private static final class Handler implements InvocationHandler {

		private final Class<?> type;
		private final IConfigFile file;
		private final String prefix;
		private final ViewOptions options;
		private final Map<Method, Object> nested = new HashMap<>();

		private Handler(Class<?> type, IConfigFile file, String prefix, ViewOptions options) {
			this.type = type;
			this.file = file;
			this.prefix = prefix;
			this.options = options;
		}

		@Override
		public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
			if (method.getDeclaringClass() == Object.class) {
				return switch (method.getName()) {
					case "toString" -> "ConfigLangView(" + type.getSimpleName() + ":" + prefix + ")";
					case "hashCode" -> System.identityHashCode(proxy);
					case "equals" -> args[0] == proxy;
					default -> null;
				};
			}
			if (method.isDefault()) {
				return InvocationHandler.invokeDefault(proxy, method, args == null ? new Object[0] : args);
			}
			if (method.getParameterCount() != 0) {
				throw new UnsupportedOperationException(method.toString());
			}
			String path = pathFor(prefix, method);
			if (isNested(method)) {
				return nested.computeIfAbsent(method, ignored -> Proxy.newProxyInstance(
						method.getReturnType().getClassLoader(),
						new Class<?>[] {method.getReturnType()},
						new Handler(method.getReturnType(), file, path, options)
				));
			}
			return convert(method, file.getValue(path), annotationDefault(method));
		}

		private Object convert(Method method, Object raw, Object annotationDefault) {
			Object value = raw != null ? raw : annotationDefault;
			Class<?> returnType = method.getReturnType();
			Type generic = method.getGenericReturnType();
			if (value == null) {
				if (returnType.isPrimitive()) {
					if (returnType == boolean.class) {
						return false;
					}
					if (returnType == int.class) {
						return 0;
					}
					if (returnType == long.class) {
						return 0L;
					}
					if (returnType == double.class) {
						return 0d;
					}
					if (returnType == float.class) {
						return 0f;
					}
				}
				if (List.class.isAssignableFrom(returnType)) {
					return List.of();
				}
				if (Set.class.isAssignableFrom(returnType)) {
					return Set.of();
				}
				if (Map.class.isAssignableFrom(returnType)) {
					return Map.of();
				}
				return null;
			}
			if (returnType == String.class) {
				return String.valueOf(value);
			}
			if (returnType == boolean.class || returnType == Boolean.class) {
				return value instanceof Boolean bool ? bool : Boolean.parseBoolean(String.valueOf(value));
			}
			if (returnType == int.class || returnType == Integer.class) {
				return value instanceof Number number ? number.intValue() : Integer.parseInt(String.valueOf(value));
			}
			if (returnType == long.class || returnType == Long.class) {
				return value instanceof Number number ? number.longValue() : Long.parseLong(String.valueOf(value));
			}
			if (returnType == double.class || returnType == Double.class) {
				return value instanceof Number number ? number.doubleValue() : Double.parseDouble(String.valueOf(value));
			}
			if (returnType.isEnum()) {
				@SuppressWarnings({"unchecked", "rawtypes"})
				Object result = Enum.valueOf((Class<Enum>) returnType, String.valueOf(value).toUpperCase(Locale.ROOT));
				return result;
			}
			if (returnType == Component.class) {
				return parseComponent(value);
			}
			if (returnType == ComponentText.class) {
				return ComponentText.create(parseComponent(value), options.adventure5Compat());
			}
			if (returnType == DateTimeFormatterWithPattern.class) {
				return new DateTimeFormatterWithPattern(String.valueOf(value));
			}
			if (returnType == ZoneId.class) {
				String zone = String.valueOf(value);
				if (zone.equalsIgnoreCase("default")) {
					return ZoneId.systemDefault();
				}
				try {
					return ZoneId.of(zone);
				} catch (DateTimeException ex) {
					throw new IllegalArgumentException("Invalid timezone " + zone, ex);
				}
			}
			if (returnType == URI.class) {
				return URI.create(String.valueOf(value));
			}
			if (returnType == ParsedDuration.class) {
				return parseDuration(String.valueOf(value));
			}
			if (returnType == ConfiguredScope.class) {
				String input = String.valueOf(value);
				if (input.isEmpty()) {
					return ConfiguredScope.defaultPunishingScope();
				}
				return ConfiguredScope.create(new ScopeParsing().parseFrom(input));
			}
			if (returnType == List.class) {
				return convertCollection(generic, asList(value), new ArrayList<>());
			}
			if (returnType == Set.class) {
				return convertCollection(generic, asList(value), new LinkedHashSet<>());
			}
			if (returnType == Map.class) {
				return convertMap(generic, value);
			}
			return value;
		}

		private Component parseComponent(Object value) {
			List<String> lines = asStringList(value);
			List<Component> components = new ArrayList<>(lines.size() * 2);
			for (String line : lines) {
				if (!components.isEmpty()) {
					components.add(Component.newline());
				}
				components.add(options.messageParser().deserialize(line));
			}
			if (components.isEmpty()) {
				return Component.empty();
			}
			if (components.size() == 1) {
				return components.get(0);
			}
			return Component.empty().children(components);
		}

		private static ParsedDuration parseDuration(String value) {
			Duration duration = new DurationParser().parse(value);
			if (duration.isNegative()) {
				throw new IllegalArgumentException(value + " must be a valid duration");
			}
			return new ParsedDuration(value, duration);
		}

		private Collection<?> convertCollection(Type generic, List<?> values, Collection<Object> output) {
			Class<?> elementType = Object.class;
			if (generic instanceof ParameterizedType parameterized) {
				Type arg = parameterized.getActualTypeArguments()[0];
				if (arg instanceof Class<?> clazz) {
					elementType = clazz;
				}
			}
			for (Object element : values) {
				output.add(convertElement(elementType, element));
			}
			if (output instanceof List<?>) {
				return List.copyOf(output);
			}
			return Set.copyOf(output);
		}

		@SuppressWarnings({"unchecked", "rawtypes"})
		private Map<?, ?> convertMap(Type generic, Object value) {
			Map<Object, Object> source;
			if (value instanceof Map<?, ?> map) {
				source = (Map<Object, Object>) map;
			} else {
				return Map.of();
			}
			Class<?> keyType = String.class;
			Class<?> valueType = String.class;
			if (generic instanceof ParameterizedType parameterized) {
				Type[] args = parameterized.getActualTypeArguments();
				if (args[0] instanceof Class<?> clazz) {
					keyType = clazz;
				}
				if (args[1] instanceof Class<?> clazz) {
					valueType = clazz;
				}
			}
			Map<Object, Object> result = new LinkedHashMap<>();
			for (Map.Entry<?, ?> entry : source.entrySet()) {
				result.put(convertElement(keyType, entry.getKey()), convertElement(valueType, entry.getValue()));
			}
			return Map.copyOf(result);
		}

		private Object convertElement(Class<?> type, Object value) {
			if (type == String.class) {
				return String.valueOf(value);
			}
			if (type.isEnum()) {
				return Enum.valueOf((Class<Enum>) (Class<?>) type, String.valueOf(value).toUpperCase(Locale.ROOT));
			}
			if (type == ParsedDuration.class) {
				return parseDuration(String.valueOf(value));
			}
			if (type == Component.class) {
				return parseComponent(value);
			}
			if (type == ComponentText.class) {
				return ComponentText.create(parseComponent(value), options.adventure5Compat());
			}
			return value;
		}

		private static List<?> asList(Object value) {
			if (value instanceof List<?> list) {
				return list;
			}
			if (value instanceof Collection<?> collection) {
				return List.copyOf(collection);
			}
			if (value instanceof Object[] array) {
				return List.of(array);
			}
			return List.of(value);
		}

		private static List<String> asStringList(Object value) {
			if (value instanceof List<?> list) {
				List<String> lines = new ArrayList<>(list.size());
				for (Object element : list) {
					lines.add(String.valueOf(element));
				}
				return lines;
			}
			String content = String.valueOf(value);
			return content.lines().toList();
		}
	}
}
