package javarogue.objects;

import javarogue.tileengine.Tile;

public interface GameObject {
	/**
	 * 
	 * @return The tile used to draw the object on the screen
	 */
	public Tile GetTile();
	
	/**
	 * @return the object type
	 */
	public ObjectTypes GetType();
	
	/**
	 * The state of the object.
	 * This defines if the object is active, unactive, and
	 * what the player can do with it
	 */
	public int GetState();	
	
	/**
	 * Performs the object action.
	 * This could affect the player, an enemy or the environment
	 */
	public void DoAction();
	
}
