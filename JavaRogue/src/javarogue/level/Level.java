package javarogue.level;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface Level {

	/**
	 *  Run the generation procedures.
	 */
	public void generate();
	
	/**
	 *  Get matrix of tiles.
	 *  
	 * @return
	 */
	public Matrix<Tile> getTileMap();

	/**
	 *  Get matrix of objects.
	 * 
	 * @return
	 */
	public Matrix<Tile> getObjectMap();
	
}
