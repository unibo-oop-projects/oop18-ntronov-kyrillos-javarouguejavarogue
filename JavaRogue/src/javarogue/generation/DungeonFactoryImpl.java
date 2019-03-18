package javarogue.generation;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class DungeonFactoryImpl implements DungeonFactory {

	private GenerationAlgorithm generationAlgorithm;
	
	@Override
	public Matrix<Tile> generateSewersTiles() {
		this.generationAlgorithm = new GenerationSewers();
		return this.generationAlgorithm.generateTiles();
	}
	
	@Override
	public Matrix<Tile> generateSewersObjects() {
		return this.generationAlgorithm.generateObjects();
	}

}
