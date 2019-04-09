/**
 * interface that allows interaction with the character
 */
package javarogue.playablecharacter;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface PlayerManager {
	/**
	 * Builds character
	 * @param tileMatrix the matrix in which the character has to move
	 * @return the character built.
	 */
	PlayableCharacter buildCharacter(Matrix<Tile> tileMatrix);
	/**
	 * Moves character
	 */
	void moveCharacter();
}
