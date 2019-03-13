package javarogue.generation.corridor;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public interface Corridor {

	public void setReferenceTileMap(Matrix<Tile> map);
	
	public void setOrigin(Position origin);
	
	public void setDestination(Position destination);
	
	public void generate();
	
}
