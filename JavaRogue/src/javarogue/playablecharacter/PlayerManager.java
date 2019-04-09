/**
 * interface that allows interaction with the character
 */
package javarogue.playablecharacter;

import javarogue.utility.Direction;

public interface PlayerManager {
	/**
	 * Builds character
	 * @param tileMatrix the matrix in which the character has to move
	 * @return the character built.
	 */
	void makeCharacter();
	/**
	 * Moves character
	 * @param direction the direction the character has to move
	 */
	void moveCharacter(Direction direction);
}
