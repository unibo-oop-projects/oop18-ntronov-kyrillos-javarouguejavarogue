package javarogue.objects;

import java.util.HashMap;
import java.util.Map;

import javarogue.behaviourmodules.StatNames;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class EquippableObject extends GameObject{

	protected final Map<StatNames, Integer> StatsIncrement;
	protected int Level;
	
	public EquippableObject(Position position, ObjectType type, Tile tile) {
		super(position, type, tile);
		
		this.StatsIncrement = new HashMap<StatNames, Integer>();
		this.Level = 1;
		
	}
	
	public Map<StatNames, Integer> GetStatsIncrements() {
		return StatsIncrement;
	}
	
	public void SetLevel(int level) {
		this.Level = level;
	}
	
	public int GetLevel() {
		return this.Level;
	}
	
}
