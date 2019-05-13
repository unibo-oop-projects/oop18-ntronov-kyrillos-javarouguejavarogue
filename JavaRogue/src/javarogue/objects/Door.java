package javarogue.objects;

import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class Door extends InteractiveObject {

	protected boolean isOpen = false;
	
	public Door(Position position, boolean horizontal) {
		super(position, ObjectType.DOOR, Tile.DOOR_VERT);
		if(horizontal) {
			this.tile = Tile.DOOR_HORZ;
		}
	}
	
	public boolean IsOpen() {
		return isOpen;
	}

	@Override
	public void DoAction() {
		isOpen = !isOpen;
		this.tile = Tile.ALPHA;
	}


}
