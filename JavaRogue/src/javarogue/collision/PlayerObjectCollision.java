package javarogue.collision;

import javarogue.objects.Chest;
import javarogue.objects.GameObject;
import javarogue.playablecharacter.PlayableCharacter;

/**
 *	Class that represents a Player-Object type collision.
 */

public class PlayerObjectCollision implements Collision {

	private final PlayableCharacter character;
	private final GameObject object;
	
	public PlayerObjectCollision(PlayableCharacter character, GameObject object) {
		this.character = character;
		this.object = object;
	}
	
	@Override
	public void execute() {
		switch(this.object.GetType()) {
			case CHEST: {
				//aggiunge content all'inventario del character
				final Chest chestObject = (Chest)this.object;
				if (chestObject.GetContent() != null) {
					this.character.addObjectToInventory(chestObject.GetContent());
					System.out.println("Picked up a " + chestObject.GetContent().toString());
				}
				break;
			}
			case DOOR: {
				this.object.DoAction();
				System.out.println("Door opened!");
				break;
			}
			default:{
				break;
			}
		}
	}
}
