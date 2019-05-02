package javarogue.objects;

import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class Chest extends GameObject {

	protected GameObject Content = null;
	
	public Chest(Position position) {
		super(position, ObjectType.CHEST, Tile.CHEST);
		// Fills the chest with an object
		// TODO Create random object
		Content = ObjectFactory.GetInstance().CreateObject(ObjectType.HEALTH_POTION, position);
	}

	@Override
	public void DoAction() {
		
	}

}
