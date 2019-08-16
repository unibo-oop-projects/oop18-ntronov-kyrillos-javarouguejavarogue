package javarogue.level;

import javarogue.generation.algorithms.Generation;
import javarogue.generation.algorithms.GenerationAlgorithm;
import javarogue.player.Player;
import javarogue.tileengine.Tile;
import javarogue.utility.Position;

/**
 * <h1>SimpleLevel</h1>
 * A game level generated with a simple generation algorithm.
 * @see Generation
 *
 */
public class SimpleLevel extends AbstractLevel{

	private GenerationAlgorithm generator;
	
	/**
	 * 
	 * Builds a level with provided size, room quantity and seed.
	 * 
	 * @param generator
	 * @param tileSet
	 */
	public SimpleLevel(int size, int roomNumber, long seed) {
		this.generator = new Generation(size, roomNumber, seed);
	}

	@Override
	public void generate() {
		this.setTileMap(this.generator.generateTiles());
		this.setObjectMap(this.generator.generateObjects());
		Position entry = null;
		for(int i = 0; i < this.getObjectMap().getRows(); i++) {
			for(int j = 0; j < this.getObjectMap().getCols(); j++) {
				if(this.getObjectMap().get(i, j).equals(Tile.STAIRS_UP)) {
					entry = new Position(i, j);
				}
			}
		}
		this.setPlayer(new Player(entry));
	}



}
