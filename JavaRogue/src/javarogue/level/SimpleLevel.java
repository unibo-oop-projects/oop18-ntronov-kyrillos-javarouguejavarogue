package javarogue.level;

import javarogue.generation.algorithms.GenerationAlgorithm;

import javarogue.generation.algorithms.Generation;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class SimpleLevel implements Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	private GenerationAlgorithm generator;

	/**
	 * 
	 * Builds a level with provided size, room quantity and seed.
	 * 
	 * @param generator
	 * @param tileSet
	 */
	public SimpleLevel(int size, int roomNumber, long seed) {
		this.generator = new Generation(size, size, roomNumber, seed);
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

}
