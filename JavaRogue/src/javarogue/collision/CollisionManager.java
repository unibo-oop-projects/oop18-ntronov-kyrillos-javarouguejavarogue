package javarogue.collision;
/**
 * Interface that allows the management of collisions.
 */

import java.util.Map;

import javarogue.objects.GameObject;

public interface CollisionManager {

	/**
	 * the <GameObject, PlayerObjectCollision> map
	 * @return the map
	 */
	public Map<GameObject, PlayerObjectCollision> getObjectPlayerCollisions();
	/*/**
	 * the <Enemy, PlayerEnemyCollision> map
	 * @return the map
	 */
	//public Map<Enemy, PlayerEnemyCollision>getEnemyPlayerCollisions();
	/**
	 * Adds a PlayerObjectCollision to its map
	 * @param object the object interested in the collision
	 * @param collision the collision.
	 */
	public void addObjectCollision(GameObject object, PlayerObjectCollision collision);
	/*/**
	 * Adds a PlayerEnemyCollision to its map
	 * @param enemy the enemy interested in the collision
	 * @param collision the collision.
	 */
	//public void addEnemyCollision(Enemy enemy, PlayerEnemyCollision collision);
	/**
	 * Executes a PlayerObjectCollision in the map.
	 * @param object the object which collision has to be executed.
	 */
	public void collideWithObject(GameObject object);
	/*/**
	 * Executes a PlayerEnemyCollision in the map.
	 * @param enemy the enemy which collision has to be executed.
	 */
	//public void collideWithEnemy(Enemy enemy);
}
