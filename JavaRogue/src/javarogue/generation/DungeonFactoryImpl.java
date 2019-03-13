package javarogue.generation;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.generation.algorithms.GenerationBurrows;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class DungeonFactoryImpl implements DungeonFactory {

	private GenerationAlgorithm generationAlgorithm;
	
	@Override
	public Matrix<Tile> generateBurrows() {
		this.generationAlgorithm = new GenerationBurrows();
		return this.generationAlgorithm.generate();
	}

}
