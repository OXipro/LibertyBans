package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.versionsupport.SoundSupport;
import org.bukkit.Sound;
import org.checkerframework.checker.nullness.qual.Nullable;

final class BukkitSoundSupport implements SoundSupport {

	@Override
	public boolean isSound(String name) {
		return getSound(name) != null;
	}

	@Override
	public @Nullable Sound getSound(String name) {
		if (name == null || name.isEmpty()) {
			return null;
		}
		try {
			return Sound.valueOf(name);
		} catch (IllegalArgumentException ignored) {
			return null;
		}
	}

	@Override
	public Sound getSoundOr(String name, Sound alternative) {
		Sound sound = getSound(name);
		return sound == null ? alternative : sound;
	}

	@Override
	public @Nullable Sound getForCurrentVersion(String v1_8, String v1_12, String v1_13) {
		Sound modern = getSound(v1_13);
		if (modern != null) {
			return modern;
		}
		Sound mid = getSound(v1_12);
		return mid != null ? mid : getSound(v1_8);
	}
}
