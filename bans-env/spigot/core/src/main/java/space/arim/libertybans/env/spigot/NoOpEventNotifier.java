package space.arim.libertybans.env.spigot;

import com.oxipro.cmu.configlang.api.language.ILanguage;
import com.oxipro.cmu.eventnotifier.api.IEventNotifier;
import com.oxipro.cmu.eventnotifier.api.NotifyContext;
import org.bukkit.entity.Player;

import java.util.Collection;

final class NoOpEventNotifier implements IEventNotifier {

	@Override
	public void notify(Player player, String eventKey) {}

	@Override
	public void notify(Player player, String eventKey, NotifyContext context) {}

	@Override
	public void notify(Player player, ILanguage language, String eventKey) {}

	@Override
	public void notify(Player player, ILanguage language, String eventKey, NotifyContext context) {}

	@Override
	public void notify(Collection<? extends Player> players, String eventKey) {}

	@Override
	public void notify(Collection<? extends Player> players, String eventKey, NotifyContext context) {}

	@Override
	public void notify(Collection<? extends Player> players, ILanguage language, String eventKey) {}

	@Override
	public void notify(Collection<? extends Player> players, ILanguage language, String eventKey, NotifyContext context) {}

	@Override
	public void reload() {}
}
