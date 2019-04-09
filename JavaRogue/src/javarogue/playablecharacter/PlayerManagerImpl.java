package javarogue.playablecharacter;

import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class PlayerManagerImpl implements PlayerManager {

	private PlayableCharacter character;
	private Level currentLevel;
	
	@Override
	public void makeCharacter() {
		this.character = new PlayableCharacter();
	}
	
	public void setLevel(Level level) {
		this.currentLevel = level;
		this.character.
	}

	@Override
	public void moveCharacter(Direction direction) {
		this.character.getMovement().changePosition(direction);
	}
}
