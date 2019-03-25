package javarogue.level;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.tileengine.Tile;
import javarogue.tileengine.TileSet;
import javarogue.utility.Matrix;

public class Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	private GenerationAlgorithm generator;
	private TileSet tileSet;

	public Level(GenerationAlgorithm generator, TileSet tileSet, int width, int height, int roomNumber) {
		this.generator = generator;
		this.tileSet = tileSet;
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

	public TileSet getTileSet() {
		return this.tileSet;
	}

}
