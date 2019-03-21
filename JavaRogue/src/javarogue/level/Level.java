package javarogue.level;

import javarogue.generation.algorithms.GenerationAlgorithm;
//TMP
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.tileengine.Tile;
import javarogue.tileengine.TileSet;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	private GenerationAlgorithm generator;
	private int width;
	private int height;
	private int roomNumber;
	private TileSet tileSet;
		
	public Level(GenerationAlgorithm generator, TileSet tileSet, int width, int height, int roomNumber) {
		this.generator = generator;
		this.tileSet = tileSet;
		this.width = width;
		this.height = height;
		this.roomNumber = roomNumber;
	}
	
	public void generate() {
		//TODO tmp debug
		this.generator = new GenerationSewers();
		
		this.tileMap = this.generator.generateTiles();
		this.objectMap = this.generator.generateObjects();
	}
	
	public Matrix<Tile> getTileMap(){
		return this.tileMap;
	}
	
	public Matrix<Tile> getObjectMap(){
		return this.objectMap;
	}
	
	public TileSet getTileSet() {
		return this.tileSet;
	}
	
	public boolean isInBounds(Position pos) {
		return pos.getX() >= 0 && pos.getY() >= 0 && pos.getX() < this.height && pos.getY() < this.width;
	}
	
	
}
