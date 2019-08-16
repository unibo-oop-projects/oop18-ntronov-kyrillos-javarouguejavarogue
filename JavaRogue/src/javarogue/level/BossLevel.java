package javarogue.level;

import javarogue.generation.algorithms.Generation;
import javarogue.player.Player;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

/**
 * <h1>BosLevel</h1>
 * A "pre-fabricated" game level to be used as boss stage.
 * @see Generation
 *
 */
public class BossLevel extends AbstractLevel {
	
	public BossLevel() {

	}
	
	@Override
	public void generate() {
		this.setTileMap(new Matrix<>(15, 15));
		this.setObjectMap(new Matrix<>(15, 15));

		this.getTileMap().fill(Tile.BLOCK);
		this.getObjectMap().fill(Tile.ALPHA);

		this.getTileMap().doubleFor(1, this.getTileMap().getRows() - 1, 1, 1, this.getTileMap().getCols() - 1, 1, (i, j) -> {
			this.getTileMap().set(i, j, Tile.FLOOR);
		});
		
		this.getObjectMap().set(5, 5, Tile.STAIRS_UP);
		this.setPlayer(new Player(new Position(5,5)));
		this.getObjectMap().set(8, 8, Tile.BOSS);
		
	}

}
