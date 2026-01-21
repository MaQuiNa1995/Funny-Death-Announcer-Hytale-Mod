package maquina1995.github.maqui.funny.death.announcer.constant;

import java.util.List;

public final class MessageUtils {
	
	/**
	 * All message list are 20 
	 */
	public static final int MESSAGES_SIZE = 20;

	public static final List<String> PHYSICAL = List.of(
			"%s tried to parry with their face.",
			"%s is now 100% flatter than before.",
			"%s forgot that bones are breakable.",
			"%s was disassembled for spare parts.",
			"%s got a free lesson in kinetic energy.",
			"%s was tenderized like a cheap steak.",
			"%s successfully blocked a hit... with their organs.",
			"%s was folded into an origami swan.",
			"%s decided to catch a heavy object with their teeth.",
			"%s was turned into a high-speed pile of meat.",
			"%s lost a debate with a blunt object.",
			"%s's ribcage is now a puzzle.",
			"%s forgot to wear their plot armor.",
			"%s was used as a stress ball.",
			"%s tried to headbutt a weapon.",
			"%s is now roughly the shape of a brick.",
			"%s got an unexpected makeover by force.",
			"%s was physically uninstalled.",
			"%s encountered a force they couldn't ignore.");

	public static final List<String> PROJECTILE = List.of(
			"%s played dodgeball and lost.",
			"%s is now a human colander.",
			"%s was ventilated for better airflow.",
			"%s caught a projectile! (In their chest).",
			"%s didn't see that one coming. Or the other five.",
			"%s was mistaken for a target dummy.",
			"%s found a very high-speed gift.",
			"%s is now 30% arrow by volume.",
			"%s forgot the 'dodge' part of 'dodge and weave'.",
			"%s took a shortcut to the afterlife via arrow.",
			"%s is now a pincushion for hire.",
			"%s was aerated for freshness.",
			"%s intercepted a bullet with their soul.",
			"%s failed the 'not being shot' challenge.",
			"%s found out that projectiles hurt.",
			"%s was turned into a Swiss cheese impersonator.",
			"%s got a piercing they didn't ask for.",
			"%s tried to catch a bullet with their eyelids.",
			"%s was hit by a flying 'oops'.",
			"%s is now sporting several new holes.");

	public static final List<String> COMMAND = List.of(
			"%s was Ctrl+Alt+Deleted.",
			"%s was alt-f4'd from reality.",
			"%s tripped over a line of code.",
			"%s was found guilty of existing.",
			"%s's free trial of 'Life' has ended.",
			"%s was syntax-errored out of the world.",
			"%s tried to divide by zero.",
			"%s was banned from the mortal coil.",
			"%s.exe has stopped working.",
			"%s was sent to the Shadow Realm by a semicolon.",
			"%s was Garbage Collected.",
			"%s suffered a fatal logic error.",
			"%s was removed by the cosmic Janitor.",
			"%s encountered a Segfault in their soul.",
			"%s was null-terminated.",
			"%s forgot to pay their existence tax.",
			"%s was wiped from the database.",
			"%s found a bug in their heartbeat.",
			"%s was forced to close by the Admin.",
			"%s's soul has been moved to /dev/null.");

	public static final List<String> DROWNING = List.of(
			"%s tried to breathe water. It didn't work.",
			"%s is now part of the local ecosystem.",
			"%s forgot they weren't a fish.",
			"%s found a very damp grave.",
			"%s is currently exploring the bottom of the food chain.",
			"%s lost a staring contest with a bubble.",
			"%s went for a swim and forgot to come back.",
			"%s discovered that lungs don't like liquid.",
			"%s is sleeping with the lobsters now.",
			"%s took 'stay hydrated' too literally.",
			"%s found out water is actually quite heavy.",
			"%s is now a professional submarine (non-functional).",
			"%s tried to drink the entire ocean.",
			"%s is auditioning for the role of a shipwreck.",
			"%s found the limits of their lung capacity.",
			"%s is blowing bubbles in the afterlife.",
			"%s became one with the H2O.",
			"%s is now a wet ghost.",
			"%s forgot how to surface.",
			"%s is currently 100% waterlogged.");

	public static final List<String> ENVIRONMENT = List.of(
			"%s was bullied by a static object.",
			"%s lost a fight with the scenery.",
			"%s was victimized by a shrub.",
			"%s found out the world is surprisingly sharp.",
			"%s was rejected by nature itself.",
			"%s somehow died to... nothing? Impressive.",
			"%s was deleted by a stiff breeze.",
			"%s got too close to the background art.",
			"%s was humiliated by an inanimate object.",
			"%s should have stayed in the main menu.",
			"%s was claimed by a rogue pixel.",
			"%s tripped over a blade of grass.", 
			"%s found a glitch in their survival.",
			"%s was outsmarted by a block.",
			"%s succumbed to the majesty of the world.",
			"%s was recycled by the terrain.",
			"%s had an unfortunate encounter with reality.",
			"%s was bullied by the map.",
			"%s decided to stop existing in this biome.",
			"%s was pruned from the world forest.");

	public static final List<String> FALL = List.of(
			"%s discovered gravity. It hurts.",
			"%s tried to bounce. They didn't.", "%s is now a permanent floor mat.",
			"%s forgot to aim for the ground softly.",
			"%s took the express elevator to the respawn screen.",
			"%s learned that 'down' is a dangerous direction.",
			"%s hit the ground and kept going mentally.",
			"%s had a very brief career in skydiving.",
			"%s's legs are now 2 inches shorter.",
			"%s failed the vibe check from 50 meters up.",
			"%s left a crater for future generations.",
			"%s learned that air isn't solid.",
			"%s tried to fly without a license.",
			"%s met the ground. The ground won.",
			"%s is now a very thin pancake.",
			"%s took a giant leap for mankind... into a hole.",
			"%s forgot about terminal velocity.",
			"%s is now much closer to the center of the earth.",
			"%s tested the fall damage. It works.",
			"%s fell for the oldest trick in the book: Gravity.");

	public static final List<String> SUFFOCATION = List.of(
			"%s tried to occupy the same space as a wall.",
			"%s became part of the architecture.",
			"%s found out that blocks are not breathable.",
			"%s was hugged to death by the terrain.",
			"%s is now a fossil in the making.",
			"%s ran out of personal space.",
			"%s was silenced by a very heavy cube.",
			"%s got stuck in a place where air isn't invited.",
			"%s became a permanent wall decoration.",
			"%s had a very claustrophobic exit.",
			"%s is now a load-bearing entity.",
			"%s forgot that air is mandatory.",
			"%s was absorbed by the scenery.",
			"%s found the limits of solid matter.",
			"%s is currently identifying as a brick.",
			"%s got a bit too close to the world.",
			"%s was entombed for being too slow.",
			"%s discovered that walls don't move for people.",
			"%s had a breathless encounter with a block.",
			"%s is now living inside the map.");

	public static final String formatDeathMessage(String message, String playerName) {
		return String.format(message, playerName);
	}

	private MessageUtils() {
		throw new IllegalArgumentException(
				"You are not allowed to instantiate a " + this.getClass().getSimpleName() + " !!");
	}
	
}
