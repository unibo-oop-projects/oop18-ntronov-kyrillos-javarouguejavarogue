package javarogue.playablecharacter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javarogue.behaviourmodules.Movable;
import javarogue.behaviourmodules.MovableImpl;
import javarogue.behaviourmodules.StatNames;
import javarogue.utility.Position;

/**
 *	Class for the playable character. It is made using the Component pattern. Model class in MVC
 */
public class PlayableCharacter {

	public Position position;
	public Level characterLevel; //livello del personaggio
	private final List<BodyPart> bodyParts;
	public Optional<BodyPart> selectedBodyPart;
	private final Skill skill;
	//public List<GameObject> inventory; //inventario: bisogna aspettare
	public Map<StatNames, Integer> statistics;
	public Condition condition;
	private Hunger hunger;
	public Movable movement;
	
	public PlayableCharacter() {
		this.characterLevel = new LevelImpl();
		this.bodyParts = new ArrayList<>();
		this.selectedBodyPart = Optional.empty();
		this.skill = Skill.NONE;
		this.condition = Condition.HEALTHY;
		this.hunger = new HungerImpl();
		this.movement = new MovableImpl();
	}
	
	public List<BodyPart> getBodyParts() {
		return Collections.unmodifiableList(this.bodyParts);
	}
	
	public Skill getSkill() {
		return this.skill;
	}
	
	public Hunger getHunger() {
		return this.hunger;
	}
}
