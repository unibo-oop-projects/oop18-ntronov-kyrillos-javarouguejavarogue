package javarogue.generation;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

/**
 * 
 * Factory for different types of generated levels.
 * Levels are:
 * Sewers - depth 0-3
 * Dungeon - depth 4-5
 * Temple - depth 6 
 *
 */
public interface DungeonFactory {

	public Matrix<Tile> generateSewersTiles();
	
	public Matrix<Tile> generateSewersObjects();
	
}
