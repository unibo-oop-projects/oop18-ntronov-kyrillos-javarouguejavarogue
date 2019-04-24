package testpackage;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.level.Level;
import javarogue.objects.GameObject;
import javarogue.objects.ObjectFactory;
import javarogue.objects.ObjectType;
import javarogue.playablecharacter.Inventory;
import javarogue.playablecharacter.InventoryImpl;
import javarogue.playablecharacter.PlayableCharacter;

public class InventoryTest {

	private static final int LEVEL_DEPTH = 5;
	
	private final Inventory inventoryTest = new InventoryImpl();
	private final ObjectFactory objectFactory = new ObjectFactory();
	
	@Test
	public void testInventoryInit() {
		this.inventoryTest.addCharacter(new PlayableCharacter(new Level(LEVEL_DEPTH)));
		assertTrue(this.inventoryTest.getInventory().size() == 0);
		assertTrue(this.inventoryTest.getCharacter().getInventoryList().size() == 0);
	}
	
	@Test
	public void testPickUp() {
		this.inventoryTest.addCharacter(new PlayableCharacter(new Level(LEVEL_DEPTH)));
		final GameObject objectOne = this.objectFactory.CreateObject(ObjectType.OBJECT_1, null);
		this.inventoryTest.loot(objectOne);
		final GameObject objectTwo = this.objectFactory.CreateObject(ObjectType.OBJECT_1, null);
		this.inventoryTest.loot(objectTwo);
		assertTrue(this.inventoryTest.getInventory().size() == 2);	
		assertTrue(this.inventoryTest.getCharacter().getInventoryList().size() == 2);
	}
	
	
}
