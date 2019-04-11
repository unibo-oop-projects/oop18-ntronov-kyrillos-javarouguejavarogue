package javarogue.playablecharacter;

import javarogue.utility.Direction;
import javarogue.utility.Position;

/**
 * class that implements PlayerManager
 */
public class PlayerManagerImpl implements PlayerManager {

	private PlayableCharacter character;
	private javarogue.level.Level currentLevel;
	
	public PlayerManagerImpl(javarogue.level.Level level) {
		this.currentLevel = level;
	}
	
	@Override
	public void makeCharacter(Position originPosition) {
		this.character = new PlayableCharacter(this.currentLevel);
		this.character.setPosition(originPosition);
	}
	
	@Override
	public void setLevel(javarogue.level.Level level) {
		this.currentLevel = level;
	}

	@Override
	public void moveCharacter(Direction direction) {
		//
		this.character.setPosition(null);
	}

	@Override
	public Position getPosition() {
		return this.character.getPosition();
	}
}
