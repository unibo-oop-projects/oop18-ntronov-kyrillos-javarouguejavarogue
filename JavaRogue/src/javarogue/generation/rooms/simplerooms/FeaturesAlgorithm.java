package javarogue.generation.rooms.simplerooms;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface FeaturesAlgorithm {

	public void setReferenceRoom(Matrix<Tile> room);
	
	public void addFeatures();
	
}
