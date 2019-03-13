package javarogue.generation.algorithms;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface GenerationAlgorithm {

	public Matrix<Tile> generate();
	
}
