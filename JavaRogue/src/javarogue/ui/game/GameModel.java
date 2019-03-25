package javarogue.ui.game;

import java.util.Optional;

import javarogue.level.Level;

/**
 * 
 * Model of the Game Window, handles the level data.
 *
 */
public interface GameModel {

	/**
	 * 
	 * @param level
	 */
	public void generateLevel(int level);
	
	/**
	 * 
	 * @return
	 */
	public Optional<Level> getLevel();
	
}
