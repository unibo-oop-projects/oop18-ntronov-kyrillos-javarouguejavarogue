package javarogue.objects;

import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public abstract class InteractiveObject extends GameObject {

	public InteractiveObject(Position position, ObjectType type, Tile tile) {
		super(position, type, tile);
	}
	
	public abstract void DoAction();

}
