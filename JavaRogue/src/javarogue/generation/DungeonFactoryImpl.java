package javarogue.generation;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class DungeonFactoryImpl implements DungeonFactory {

	private GenerationAlgorithm generationAlgorithm;
	
	@Override
	public Matrix<Tile> generateSewers() {
		this.generationAlgorithm = new GenerationSewers();
		return this.generationAlgorithm.generate();
	}

}
