package javarogue.playablecharacter;

import javarogue.behaviourmodules.Movable;
import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
import javarogue.utility.Position;

/**
 * class that implements PlayerManager
 */
public class PlayerManagerImpl implements PlayerManager, Movable {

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
	/**
	 * the character.
	 * @return the character.
	 */
	@Override
	public PlayableCharacter getCharacter() {
		return this.character;
	}

	@Override
	public void changePosition(Direction direction) {
		// TODO Auto-generated method stub
		final Position futurePosition = direction.newPos(this.getPosition());
		if (this.currentLevel.getTileMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.FLOOR)) {
			this.character.setPosition(futurePosition);
		}
	}
}
