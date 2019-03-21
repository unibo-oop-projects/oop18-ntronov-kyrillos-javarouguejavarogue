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

	private Position position;
	private Level characterLevel; //livello del personaggio
	private final List<BodyPart> bodyParts;
	private Optional<BodyPart> selectedBodyPart;
	private final Skill skill;
	//private List<GameObject> inventory; //inventario: bisogna aspettare
	private Map<StatNames, Integer> statistics;
	private Condition condition;
	private Hunger hunger;
	private Movable movement;
	
	public PlayableCharacter() {
		this.characterLevel = new LevelImpl();
		this.bodyParts = new ArrayList<>();
		this.selectedBodyPart = Optional.empty();
		this.skill = Skill.NONE;
		this.condition = Condition.HEALTHY;
		this.hunger = new HungerImpl();
		this.movement = new MovableImpl();
	}
	
	public Position getPosition() {
		return this.position;
	}
	
	public Level getLevel() {
		return this.characterLevel;
	}
	
	public List<BodyPart> getBodyParts() {
		return Collections.unmodifiableList(this.bodyParts);
	}
	
	public Optional<BodyPart> getSelectedBodyPart(){
		return this.selectedBodyPart;
	}
	
	public Skill getSkill() {
		return this.skill;
	}
	
	public Map<StatNames, Integer> getStatistics(){
		return Collections.unmodifiableMap(this.statistics);
	}
	
	public Condition getCondition() {
		return this.condition;
	}
	
	public Hunger getHunger() {
		return this.hunger;
	}
	
	public Movable getMovement() {
		return this.movement;
	}
}
