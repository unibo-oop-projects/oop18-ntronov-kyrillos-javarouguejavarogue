package javarogue.objects;

import javarogue.tileengine.Tile;

public abstract class GameObject {
	
	protected Tile _tile = null;
	protected ObjectType _type = null;
	protected ObjectState _state = null;
	
	/**
	 * 
	 * @return The tile used to draw the object on the screen
	 */
	public Tile GetTile() {
		return _tile;
	}
	
	/**
	 * @return the object type
	 */
	public ObjectType GetType() {
		return _type;
	}
	
	/**
	 * The state of the object.
	 * This defines if the object is active, unactive, and
	 * what the player can do with it
	 */
	public ObjectState GetState() {
		return _state;
	}
	
	/**
	 * Performs the object action.
	 * This could affect the player, an enemy or the environment
	 */
	abstract void DoAction();
	
}
