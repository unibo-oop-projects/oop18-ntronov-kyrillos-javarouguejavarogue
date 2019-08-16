package javarogue.level;

import javarogue.tileengine.Tile;
import javarogue.ui.game.GameController;
import javarogue.utility.Matrix;
import javarogue.utility.Position;
import javarogue.utility.Translation;

/**
 * <h1>Level</h1>
 * A game level with associated data and data handling.
 *
 */
public interface Level {

	/**
	 * Run the generation procedures.
	 */
	public void generate();

	/**
	 * 
	 * @return Level tiles
	 */
	public Matrix<Tile> getTileMap();

	/**
	 * 
	 * @return Level objects
	 */
	public Matrix<Tile> getObjectMap();

	/**
	 * 
	 * @return {@link Position} of player
	 * @see Player
	 */
	public Position getPlayerPos();
	
	/**
	 * Signal the player to be moved via {@link Translation}.
	 * @param trans Translation to be used to move the player
	 */
	public void moveCharacter(Translation trans);
	
	/**
	 * 
	 * @param controller link Controller for collision actions.
	 */
	public void setController(GameController controller);
	
}
