package javarogue.ui.game;

import java.util.Optional;

import javarogue.level.Level;

/**
 * 
 * Controller of the Game Window, handles the player input.
 *
 */
public interface GameController {

	/**
	 * 
	 * @param model
	 */
	public void setModel(GameModel model);

	/**
	 * 
	 * @param level
	 */
	public void generateLevel(int level);
	
	/**
	 * 
	 * @return
	 */
	public Optional<Level> getCurrentLevel();
	
}
