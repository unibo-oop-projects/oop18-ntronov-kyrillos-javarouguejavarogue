package javarogue.level;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface Level {

	public void generate();
	
	public Matrix<Tile> getTileMap();

	public Matrix<Tile> getObjectMap();
	
}
