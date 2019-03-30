package javarogue.playablecharacter;

import java.util.List;

/**
 *  Class that implements the interface Level
 */
public class LevelImpl implements Level {	
	
	private static final int[] EXPERIENCE_TO_LEVEL_UP = {10, 25, 50, 100, 200, 400, 800};
	private int currentLevel;
	private int totalExperience;
	private int currentExperience;
	private final int levelCap = EXPERIENCE_TO_LEVEL_UP.length;
	private PlayableCharacter character;
	private List<BodyPart> characterBodyParts;
	
	public LevelImpl() {
		// TODO Auto-generated constructor stub
		this.currentLevel = 1;
		this.totalExperience = 0;
		this.currentExperience = 0;
	}

	@Override
	public int getLevel() {
		// TODO Auto-generated method stub
		return this.currentLevel;
	}

	@Override
	public int getExperience() {
		// TODO Auto-generated method stub
		return this.currentExperience;
	}

	@Override
	public void addExperience(int toAdd) {
		// TODO Auto-generated method stub
		this.totalExperience += toAdd;
		int stillToAdd = toAdd;
		while (stillToAdd > 0 && this.currentLevel <= this.levelCap) {
			//-1 because the array is not 1 based, while the "0" for the level is 1
			if (EXPERIENCE_TO_LEVEL_UP[this.currentLevel - 1] <= this.totalExperience) {   
				//this.totalExperience = EXPERIENCE_TO_LEVEL_UP[this.currentLevel - 1];
				stillToAdd -= EXPERIENCE_TO_LEVEL_UP[this.currentLevel - 1];
				raiseLevel();
			} else {
				this.currentExperience += stillToAdd;
				stillToAdd = 0;
			}		
		}
	}
	/**
	 * Method that permits the level to be raised.
	 */
	@Override
	public void raiseLevel() {
		// TODO Auto-generated method stub
		this.currentLevel++;
		this.currentExperience = 0;
		for (final BodyPart bp : this.characterBodyParts) {
			bp.levelUpPart();
		}
		this.character.raiseStats();	
	}

	@Override
	public void addCharacter(PlayableCharacter character) {
		// TODO Auto-generated method stub
		this.character = character;
		this.characterBodyParts = character.getBodyParts();
	}

	/**
	 * Method that
	 * @return the character
	 */
	public PlayableCharacter getCharacter() {
		return this.character;
	}
}
