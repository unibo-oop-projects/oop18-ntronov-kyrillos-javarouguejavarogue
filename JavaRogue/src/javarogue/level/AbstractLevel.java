package javarogue.level;

import java.util.Random;

import javarogue.player.Player;
import javarogue.tileengine.Tile;
import javarogue.ui.game.GameController;
import javarogue.utility.Matrix;
import javarogue.utility.Position;
import javarogue.utility.Translation;

/**
 * <h1>AbstractLevel</h1>
 * 
 * Abstract class to be used as a {@link Level} framework.
 *
 */
public abstract class AbstractLevel implements Level {

	private Matrix<Tile> tileMap;
	private Matrix<Tile> objectMap;
	
	private GameController controller;
	
	private Player player;
	
	@Override
	public Matrix<Tile> getTileMap() {
		return this.tileMap;
	}

	@Override
	public Matrix<Tile> getObjectMap() {
		return this.objectMap;
	}

	@Override
	public Position getPlayerPos() {
		return this.player.getPosition();
	}

	@Override
	public void moveCharacter(Translation trans) {
		Position newPos = this.player.getPosition().clone();
		newPos.translate(trans.getDx(), trans.getDy());
		Tile newTile = this.tileMap.get(newPos.getX(), newPos.getY());
		switch (newTile) {
		case FLOOR:
		case FLOOR_VAULT:
			this.player.move(trans.getDx(), trans.getDy());
			break;
		case WATER:
			int roll = new Random().nextInt(3);
			if (roll != 0) {
				this.player.move(trans.getDx(), trans.getDy());
			}
			break;
		default:
			break;
		}
		Tile newObject = this.objectMap.get(newPos.getX(), newPos.getY());
		switch (newObject) {
		case STAIRS_UP:
			this.controller.changeLevel(this.controller.getCurrentDepth() - 1);
			break;
		case STAIRS_DOWN:
			this.controller.changeLevel(this.controller.getCurrentDepth() + 1);
			break;
		default:
			break;
		}
	}

	@Override
	public void setTileMap(Matrix<Tile> map){
		this.tileMap = map;
	}
	
	@Override
	public void setObjectMap(Matrix<Tile> map){
		this.objectMap = map;
	}
	
	@Override
	public void setPlayer(Player player) {
		this.player = player;
	}
	
	@Override
	public void setController(GameController controller) {
		this.controller = controller;
	}
}
