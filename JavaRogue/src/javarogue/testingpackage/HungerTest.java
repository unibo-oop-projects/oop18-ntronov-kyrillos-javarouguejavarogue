package javarogue.testingpackage;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.playablecharacter.HungerImpl;

public class HungerTest {

	private HungerImpl hungerTest = new HungerImpl();
	private static final int MAX_HUNGER = 100;
	private static final int AFTER_ONE = 99;
	private static final int AFTER_TEN = 90;
	
	@Test
	public void testInitialization() {
		assertTrue(this.hungerTest.getCurrentHunger() == MAX_HUNGER);
	}
	
	@Test
	public void testDecrasing() {
		this.hungerTest.decrease();
		assertTrue(this.hungerTest.getCurrentHunger() == AFTER_ONE);
	}
	
	@Test
	public void testReplenishingAndMultipleDecrease() {
		this.hungerTest.refill();
		assertTrue(this.hungerTest.getCurrentHunger() == MAX_HUNGER);
		for (int cycling = 0; cycling < 10; cycling++) {
			this.hungerTest.decrease();
		}
		assertTrue(this.hungerTest.getCurrentHunger() == AFTER_TEN);
	}
	
	@Test
	public void testNotZeroAndAdd() {
		this.hungerTest.refill();
		for (int cycling = 0; cycling < 105; cycling++) {
			this.hungerTest.decrease();
		}
		assertFalse(this.hungerTest.getCurrentHunger() < 0);
		this.hungerTest.addFood(AFTER_TEN);
		assertTrue(this.hungerTest.getCurrentHunger() == AFTER_TEN);
	}
}
