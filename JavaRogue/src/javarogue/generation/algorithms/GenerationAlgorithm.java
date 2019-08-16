package javarogue.generation.algorithms;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

/**
 * <h1>GenerationAlgorithm</h1>
 * Algorithm for generation of rooms and objects in a level.
 *
 */
public interface GenerationAlgorithm {

	/**
	 * Generate static background tiles.
	 * @return generated tiles matrix
	 */
	public Matrix<Tile> generateTiles();
	
	/**
	 * Generate game objects.
	 * @return generated object tile matrix.
	 */
	public Matrix<Tile> generateObjects();
	
}
