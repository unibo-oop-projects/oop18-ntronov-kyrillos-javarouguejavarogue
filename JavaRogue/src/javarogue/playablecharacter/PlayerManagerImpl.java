package javarogue.playablecharacter;

import javarogue.utility.Direction;
import javarogue.utility.Position;

/**
 * class that implements PlayerManager
 */
public class PlayerManagerImpl implements PlayerManager {

	private PlayableCharacter character;
	private javarogue.level.Level currentLevel;
	private Position origin;
	
	@Override
	public void makeCharacter(Position originPosition) {
		this.character = new PlayableCharacter();
		this.character.makeMovement(currentLevel.getTileMap(), origin);
		this.origin = originPosition;
	}
	
	@Override
	public void setLevel(javarogue.level.Level level) {
		this.currentLevel = level;
	}

	@Override
	public void moveCharacter(Direction direction) {
		this.character.getMovement().changePosition(direction);
	}
}
