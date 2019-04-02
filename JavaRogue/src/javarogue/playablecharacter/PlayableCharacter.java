package javarogue.playablecharacter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javarogue.behaviourmodules.Movable;
import javarogue.behaviourmodules.MovableImpl;
import javarogue.behaviourmodules.StatNames;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

/**
 *	Class for the playable character. It is made using the Component pattern. Model class in MVC
 */
public class PlayableCharacter {

	private Position position;
	private final Level characterLevel; //livello del personaggio
	private final List<BodyPart> bodyParts;
	private final Optional<BodyPart> selectedBodyPart;
	private final Skill skill;
	//private List<GameObject> inventory; //inventario: bisogna aspettare
	private final Map<StatNames, Integer> statistics;
	private final Condition condition;
	private final Hunger hunger;
	private final Movable movement;
	
	public PlayableCharacter(Matrix<Integer> movementMatrix, Position beginPosition) {
		this.characterLevel = new LevelImpl();
		this.bodyParts = new ArrayList<>();
		addBodyParts();
		this.selectedBodyPart = Optional.empty();
		this.skill = Skill.NONE;
		this.statistics = new HashMap<StatNames, Integer>();
		calculateStats();
		this.condition = Condition.HEALTHY;
		this.hunger = new HungerImpl();
		this.movement = new MovableImpl(movementMatrix, beginPosition);
		this.characterLevel.addCharacter(this);
	}
	
	private void calculateStats() {
		// TODO Auto-generated method stub
		for (final BodyPart part : this.bodyParts) {
			final Map<StatNames, Integer> partStats = part.getStatistics();
			partStats.forEach((key, value) -> this.statistics.merge(key, value, Integer::sum));
		}
	}
	
	/**
	 * method that raises character's statistics.
	 */
	public void raiseStats() {
		this.statistics.clear();
		/*for (final BodyPart part : this.bodyParts) {
			final Map<StatNames, Integer> partStats = part.getStatistics();
			partStats.forEach((key, value) -> this.statistics.merge(key, value, Integer::sum));
		}*/
		this.calculateStats();
	}

	private void addBodyParts() {
		// TODO Auto-generated method stub
		final Map<StatNames, Integer> baseStats = new HashMap<StatNames, Integer>();
		baseStats.put(StatNames.HP, 20);
		baseStats.put(StatNames.ATTACK, 5);
		baseStats.put(StatNames.DEFENSE, 5);
		this.bodyParts.add(new BodyPartImpl("HEAD", new HashMap<StatNames, Integer>(baseStats)));
		this.bodyParts.add(new BodyPartImpl("BODY", new HashMap<StatNames, Integer>(baseStats)));
		this.bodyParts.add(new BodyPartImpl("LEGS", new HashMap<StatNames, Integer>(baseStats)));
		this.bodyParts.add(new BodyPartImpl("HANDS", new HashMap<StatNames, Integer>(baseStats)));
		this.bodyParts.add(new BodyPartImpl("FEET", new HashMap<StatNames, Integer>(baseStats)));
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
