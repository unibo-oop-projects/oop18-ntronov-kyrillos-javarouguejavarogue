package javarogue.level;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	private final GenerationAlgorithm generator;
	private final int depth;

	/**
	 * 
	 * Builds a level of provided depth.
	 * 
	 * @param generator
	 * @param tileSet
	 */
	public Level(int depth) {
		this.depth = depth;
		this.generator = this.determineGeneration(this.depth);
	}

	public void generate() {
		this.tileMap = this.generator.generateTiles();
		this.objectMap = this.generator.generateObjects();
	}

	public Matrix<Tile> getTileMap() {
		return this.tileMap;
	}

	public Matrix<Tile> getObjectMap() {
		return this.objectMap;
	}

	private GenerationAlgorithm determineGeneration(int depth) {
		GenerationAlgorithm gen;
		switch (depth) {
		case 0:
			gen = new GenerationSewers(30, 30, 8);
			break;
		case 1:
			gen = new GenerationSewers(40, 40, 10);
			break;
		case 2:
			gen = new GenerationSewers(50, 50, 12);
			break;
		default:
			gen = null;
		}
		return gen;
	}

}
