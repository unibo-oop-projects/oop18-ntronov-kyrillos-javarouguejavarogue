package javarogue.generation;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

/**
 * 
 * Factory for different types of generated levels.
 *
 */
public interface DungeonFactory {

	public Matrix<Tile> generateBurrows();
	
}
