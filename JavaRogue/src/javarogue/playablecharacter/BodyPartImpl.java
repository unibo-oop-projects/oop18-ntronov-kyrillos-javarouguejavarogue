package javarogue.playablecharacter;
import java.util.Collections;
/**
 * Class that implements the interface BodyPart
 */
import java.util.Map;

import javarogue.behaviourmodules.StatNames;

public class BodyPartImpl implements BodyPart{

	private final String name;
	private final Condition condition;
	private final Map<StatNames, Integer> statistics;
	//private Optional<GameObject> equippedObject
	
	public BodyPartImpl(String name, Map<StatNames, Integer> baseStats) {	
		// TODO Auto-generated constructor stub
		this.name = name;
		this.condition = Condition.HEALTHY;
		this.statistics = baseStats;
	}
	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public Condition getCondition() {
		// TODO Auto-generated method stub
		return this.condition;
	}

	@Override
	public Map<StatNames, Integer> getStatistics() {
		// TODO Auto-generated method stub
		return Collections.unmodifiableMap(this.statistics);
	}
	@Override
	public void levelUpPart() {
		// TODO Auto-generated method stub
		
	}

}
