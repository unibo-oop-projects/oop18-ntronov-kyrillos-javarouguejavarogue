package javarogue.level;

import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.playablecharacter.PlayerManager;
import javarogue.playablecharacter.PlayerManagerImpl;
import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	private Position playerPos;
	
	private final GenerationAlgorithm generator;
	private final int depth;
	
	private final PlayerManager player;
	
	//TODO implement better
	Position start;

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
		this.player = new PlayerManagerImpl(this);
	}

	public void generate() {
		this.tileMap = this.generator.generateTiles();
		this.objectMap = this.generator.generateObjects();
		this.objectMap.doubleFor((i,j) -> {
			if(this.objectMap.get(i, j).equals(Tile.STAIRS_UP)) {
				start = new Position(i, j);
			}
		});
		this.player.makeCharacter(start);
		this.playerPos = start;
	}
	
	public void moveCharacter(Direction direction) {
		//System.out.println("character in position " + this.player.getCharacter().getPosition());
		this.player.changePosition(direction);
		//System.out.println("character moved in direction " + direction.toString());
		//System.out.println("character in position " + this.player.getCharacter().getPosition());
	}
	
	public Position getPlayer() {
		return this.playerPos;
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
