package maquina1995.github.maqui.funny.death.announcer.service;

import java.awt.Color;
import java.util.Random;

import javax.annotation.Nonnull;

import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.modules.entity.damage.DeathComponent;
import com.hypixel.hytale.server.core.modules.entity.damage.DeathSystems.OnDeathSystem;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import maquina1995.github.maqui.funny.death.announcer.constant.MessageUtils;

public class DeathSystemService extends OnDeathSystem {

	private static final Random RANDOM = new Random();

	@Override
	public Query<EntityStore> getQuery() {
		return Player.getComponentType();
	}

	@Override
	public void onComponentAdded(Ref<EntityStore> ref, @Nonnull DeathComponent component,
			@Nonnull Store<EntityStore> store, @Nonnull CommandBuffer<EntityStore> commandBuffer) {

		Player playerComponent = store.getComponent(ref, Player.getComponentType());
		if (playerComponent != null) {
			String playerName = playerComponent.getDisplayName();

			String damageCause = component.getDeathCause().getId();

			int messageIndexSelected = RANDOM.nextInt(MessageUtils.MESSAGES_SIZE);

			String deathMessage = switch (damageCause) {
			case "Physical" -> MessageUtils.PHYSICAL.get(messageIndexSelected);
			case "Projectile" -> MessageUtils.PROJECTILE.get(messageIndexSelected);
			case "Command" -> MessageUtils.COMMAND.get(messageIndexSelected);
			case "Drowning" -> MessageUtils.DROWNING.get(messageIndexSelected);
			case "Environment" -> MessageUtils.ENVIRONMENT.get(messageIndexSelected);
			case "Fall" -> MessageUtils.FALL.get(messageIndexSelected);
			case "Suffocation" -> MessageUtils.SUFFOCATION.get(messageIndexSelected);
			default -> "%s perished mysteriously...";
			};

			String formattedMessage = MessageUtils.formatDeathMessage(deathMessage, playerName);
			Universe.get().sendMessage(Message.raw(formattedMessage).color(Color.RED));
		}
	}

}
