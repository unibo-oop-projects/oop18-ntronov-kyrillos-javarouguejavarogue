package javarogue.testingpackage;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.behaviourmodules.StatNames;
import javarogue.playablecharacter.LevelImpl;
import javarogue.playablecharacter.PlayableCharacter;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class LevelTest {

	private static final int[] EXPERIENCE_TO_LEVEL_UP = {10, 25, 50, 100, 200, 400, 800};
	private static final int ADD_NO_LEVEL_UP = 5;
	private static final int INIT_MATRIX = 5;
	private static final int HP_LEVEL_2 = 110;
	private static final int ATK_LEVEL_2 = 30;
	private static final int DEF_LEVEL_2 = 30;
	private static final int ADD_TO_EXCEED_CAP = 1600;
	
	private final LevelImpl levelTest = new LevelImpl();
	
	@Test
	public void testInitialization() {
		assertTrue(this.levelTest.getLevel() == 1);
		assertTrue(this.levelTest.getExperience() == 0);
	}
	
	@Test
	public void testAddExperienceNoLevelUp() {
		this.levelTest.addCharacter(new PlayableCharacter(new Matrix<Integer>(INIT_MATRIX, INIT_MATRIX), new Position(0, 0)));
		this.levelTest.addExperience(ADD_NO_LEVEL_UP);
		assertTrue(this.levelTest.getExperience() == ADD_NO_LEVEL_UP);
		assertTrue(this.levelTest.getLevel() == 1);
	}
	
	@Test
	public void testLevelUp() {
		this.levelTest.addCharacter(new PlayableCharacter(new Matrix<Integer>(INIT_MATRIX, INIT_MATRIX), new Position(0, 0)));
		this.levelTest.addExperience(LevelTest.EXPERIENCE_TO_LEVEL_UP[0]);   //trying to level up by one
		assertTrue(this.levelTest.getExperience() == 0);
		assertTrue(this.levelTest.getLevel() == 2);
		assertTrue(this.levelTest.getCharacter().getStatistics().get(StatNames.HP) == HP_LEVEL_2);
		assertTrue(this.levelTest.getCharacter().getStatistics().get(StatNames.ATTACK) == ATK_LEVEL_2);
		assertTrue(this.levelTest.getCharacter().getStatistics().get(StatNames.DEFENSE) == DEF_LEVEL_2);
	}
	
	@Test
	public void testLevelCap() {
		this.levelTest.addCharacter(new PlayableCharacter(new Matrix<Integer>(INIT_MATRIX, INIT_MATRIX), new Position(0, 0)));
		this.levelTest.addExperience(ADD_TO_EXCEED_CAP);
		assertTrue(this.levelTest.getLevel() == LevelTest.EXPERIENCE_TO_LEVEL_UP.length + 1);
		assertFalse(this.levelTest.getExperience() == 15);
	}
}
