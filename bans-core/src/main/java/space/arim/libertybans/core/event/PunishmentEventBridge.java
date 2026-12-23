package space.arim.libertybans.core.event;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import space.arim.libertybans.api.event.PostPardonEvent;
import space.arim.libertybans.api.event.PostPunishEvent;
import space.arim.libertybans.api.punish.Punishment;
import space.arim.libertybans.core.Part;
import space.arim.omnibus.Omnibus;
import space.arim.omnibus.events.AsynchronousEventConsumer;
import space.arim.omnibus.events.EventFireController;
import space.arim.omnibus.events.ListenerPriorities;
import space.arim.omnibus.events.RegisteredListener;
import space.arim.omnibus.util.ThisClass;

@Singleton
public final class PunishmentEventBridge implements Part {

	private static final Logger LOGGER = LoggerFactory.getLogger(ThisClass.get());

	private final Omnibus omnibus;
	private final PunishmentNotifier notifier;

	private RegisteredListener punishListener;
	private RegisteredListener pardonListener;

	@Inject
	public PunishmentEventBridge(Omnibus omnibus, PunishmentNotifier notifier) {
		this.omnibus = omnibus;
		this.notifier = notifier;
	}

	@Override
	public void startup() {
		punishListener = omnibus.getEventBus().registerListener(
				PostPunishEvent.class, ListenerPriorities.NORMAL, new PunishConsumer());
		pardonListener = omnibus.getEventBus().registerListener(
				PostPardonEvent.class, ListenerPriorities.NORMAL, new PardonConsumer());
	}

	@Override
	public void restart() {}

	@Override
	public void shutdown() {
		if (punishListener != null) {
			omnibus.getEventBus().unregisterListener(punishListener);
			punishListener = null;
		}
		if (pardonListener != null) {
			omnibus.getEventBus().unregisterListener(pardonListener);
			pardonListener = null;
		}
	}

	private void logStructured(String action, Punishment punishment, boolean silent) {
		LOGGER.info(
				"libertybans_event action={} type={} id={} victim={} operator={} silent={} reason={}",
				action,
				punishment.getType(),
				punishment.getIdentifier(),
				punishment.getVictim(),
				punishment.getOperator(),
				silent,
				punishment.getReason()
		);
	}

	private final class PunishConsumer implements AsynchronousEventConsumer<PostPunishEvent> {
		@Override
		public void acceptAndContinue(PostPunishEvent event, EventFireController controller) {
			Punishment punishment = event.getPunishment();
			logStructured("punish", punishment, event.isSilent());
			notifier.notifyPunish(punishment, event.isSilent());
			controller.continueFire();
		}
	}

	private final class PardonConsumer implements AsynchronousEventConsumer<PostPardonEvent> {
		@Override
		public void acceptAndContinue(PostPardonEvent event, EventFireController controller) {
			Punishment punishment = event.getPunishment();
			logStructured("pardon", punishment, event.isSilent());
			notifier.notifyPardon(punishment, event.isSilent());
			controller.continueFire();
		}
	}
}
