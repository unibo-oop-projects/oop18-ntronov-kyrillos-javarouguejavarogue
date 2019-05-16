package javarogue.collision;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javarogue.objects.GameObject;
import javarogue.playablecharacter.PlayableCharacter;

public class CollisionManagerImpl implements CollisionManager {

	private final PlayableCharacter character;
	private final Map<GameObject, PlayerObjectCollision> playerObjectCollisions;
	//public Map<Enemy, PlayerEnemyCollision> playerEnemyCollisions;
	
	public CollisionManagerImpl(PlayableCharacter character) {
		this.character = character;
		this.playerObjectCollisions = new HashMap<GameObject, PlayerObjectCollision>();
		//this.playerEnemyCollisions = new HashMap<Enemy, PlayerEnemyCollision>();
	}
	@Override
	public Map<GameObject, PlayerObjectCollision> getObjectPlayerCollisions() {
		return Collections.unmodifiableMap(this.playerObjectCollisions);
	}

	@Override
	public void addObjectCollision(GameObject object, PlayerObjectCollision collision) {
		this.playerObjectCollisions.put(object, new PlayerObjectCollision(this.character, object));
	}

	@Override
	public void collideWithObject(GameObject object) {
		if (this.playerObjectCollisions.containsKey(object)) {
			this.playerObjectCollisions.get(object).execute();
		}
	}

}
