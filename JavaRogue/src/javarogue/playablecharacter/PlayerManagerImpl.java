package javarogue.playablecharacter;

import javarogue.behaviourmodules.Movable;
import javarogue.objects.GameObject;
import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
import javarogue.utility.Position;

/**
 * class that implements PlayerManager
 */
public class PlayerManagerImpl implements PlayerManager, Movable {

	private PlayableCharacter character;
	private javarogue.level.Level currentLevel;
	private final Inventory characterInventory;
	
	public PlayerManagerImpl(javarogue.level.Level level) {
		this.currentLevel = level;
		this.characterInventory = new InventoryImpl();
	}
	
	@Override
	public void makeCharacter(Position originPosition) {
		this.character = new PlayableCharacter(this.currentLevel);
		this.character.setPosition(originPosition);
		this.characterInventory.addCharacter(this.character);
	}
	
	@Override
	public void setLevel(javarogue.level.Level level) {
		this.currentLevel = level;
	}

	@Override
	public void moveCharacter(Direction direction) {
		//
		this.character.setPosition(null);
	}

	@Override
	public Position getPosition() {
		return this.character.getPosition();
	}

	@Override
	public PlayableCharacter getCharacter() {
		return this.character;
	}

	@Override
	public void changePosition(Direction direction) {
		final Position futurePosition = direction.newPos(this.getPosition());
		//System.out.println("Position is " + futurePosition);
		if (checkNonOutOfBounds(futurePosition) && canCollide(futurePosition)) {
			if (this.currentLevel.getTileMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.FLOOR)) {
				this.character.setPosition(futurePosition);
			}
		}
	}
	
	/**
	 * checks if the character can collide with the object (if any) in futurePosition
	 * @param futurePosition the position 
	 * @return if the character can collide
	 */
	private boolean canCollide(Position futurePosition) {
		if (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.ENEMY_1)
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.ENEMY_2))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.ENEMY_3))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.ENEMY_4))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.ENEMY_5))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.SHRINE))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.CHEST))
				|| (this.currentLevel.getObjectMap().get(futurePosition.getX(), futurePosition.getY()).equals(Tile.FOUNTAIN))){
			return false;
		}
		return true;
	}

	/**
	 * checks if the future position the character will move is in the bounds of the matrix
	 * @param futurePosition the position
	 * @return if the character can move
	 */
	private boolean checkNonOutOfBounds(Position futurePosition) {
		if ((futurePosition.getX() >= 0) && (futurePosition.getX() < this.currentLevel.getTileMap().getRows())
		 && (futurePosition.getY() >= 0) && (futurePosition.getY() < this.currentLevel.getTileMap().getRows())) {
			return true;
		}
		return false;
	}

	@Override
	public Inventory getInventory() {
		return this.characterInventory;
	}
	
	@Override
	public void addToInventory(GameObject loot) {
		this.characterInventory.loot(loot);
	}
	
	@Override
	public void equipObject(GameObject toEquip) {
		this.characterInventory.equip(toEquip);
	}
}
