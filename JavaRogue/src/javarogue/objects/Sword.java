package javarogue.objects;

import javarogue.behaviourmodules.StatNames;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class Sword extends EquippableObject {
	
	public Sword(Position position) {
		super(position, ObjectType.SWORD_1, Tile.WEAPON);
		// Fill the StatIncrement hashmap
		this.StatsIncrement.put(StatNames.ATTACK, 5 * Level);
	}
			

}
