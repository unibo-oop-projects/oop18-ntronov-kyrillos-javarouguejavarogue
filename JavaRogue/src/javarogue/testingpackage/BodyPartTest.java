package javarogue.testingpackage;

import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

import javarogue.behaviourmodules.StatNames;
import javarogue.playablecharacter.BodyPartImpl;
public class BodyPartTest {
	
	private static final String TEST_NAME = "Test";
	private static final int BASE_HP = 5;
	private static final int BASE_ATTACK = 3;
	private static final int BASE_DEFENSE = 3;
	private static final int HP_AFTER_LEVEL_UP = 7;
	private static final int ATK_AFTER_LEVEL_UP = 4;
	private static final int DEF_AFTER_LEVEL_UP = 4;
	
	private final Map<StatNames, Integer> testStat = new HashMap<>();
	private BodyPartImpl partTest;
	
	private void fillTestMap() {
		this.testStat.put(StatNames.HP, BASE_HP);
		this.testStat.put(StatNames.ATTACK, BASE_ATTACK);
		this.testStat.put(StatNames.DEFENSE, BASE_DEFENSE);
	}
	
	@Test
	public void testInitialization() {
		fillTestMap();
		this.partTest = new BodyPartImpl(TEST_NAME, testStat);
		assertTrue(this.partTest.getName() == TEST_NAME && this.partTest.getStatistics().equals(testStat));
	}
	
	@Test
	public void testPartLevelUp() {
		fillTestMap();
		this.partTest = new BodyPartImpl(TEST_NAME, testStat);
		this.partTest.levelUpPart();
		assertTrue(this.partTest.getStatistics().get(StatNames.HP) == HP_AFTER_LEVEL_UP);
		assertTrue(this.partTest.getStatistics().get(StatNames.ATTACK) == ATK_AFTER_LEVEL_UP);
		assertTrue(this.partTest.getStatistics().get(StatNames.DEFENSE) == DEF_AFTER_LEVEL_UP);
	}
}
