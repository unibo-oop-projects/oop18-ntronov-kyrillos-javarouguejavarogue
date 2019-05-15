package testpackage;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.collision.PlayerObjectCollision;
import javarogue.level.Level;
import javarogue.objects.Chest;
import javarogue.objects.GameObject;
import javarogue.objects.ObjectFactory;
import javarogue.objects.ObjectType;
import javarogue.playablecharacter.PlayableCharacter;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

public class PlayerObjectCollisionTest {

	private static final int LEVEL_DEPTH = 5;
	
	private final ObjectFactory factory = new ObjectFactory();
	private final PlayableCharacter character = new PlayableCharacter(new Level(LEVEL_DEPTH));
	
	@Test
	public void testDoorCollision(){
		final GameObject door = this.factory.CreateObject(ObjectType.DOOR, new Position(0, 0));
		final PlayerObjectCollision testCollision = new PlayerObjectCollision(this.character, door);
		testCollision.execute();
		assertTrue(door.GetTile() == Tile.ALPHA);
	}
	
	@Test
	public void testChestCollision() {
		final Chest chest = (Chest) this.factory.CreateObject(ObjectType.CHEST, new Position(0, 0));
		final PlayerObjectCollision testCollision = new PlayerObjectCollision(this.character, chest);
		testCollision.execute();
		assertTrue(chest.GetContent().equals(character.getInventoryList().get(0)));
	}
}
