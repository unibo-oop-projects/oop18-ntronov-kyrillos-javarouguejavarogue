package javarogue.objects;

import javarogue.behaviourmodules.StatNames;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class Armor extends EquippableObject {
	
	public Armor(Position position) {
		super(position, ObjectType.ARMOR_1, Tile.ARMOR);
		// Fill the StatIncrement hashmap
		this.StatsIncrement.put(StatNames.DEFENSE, 5 * Level);
	}


}
