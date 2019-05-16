package javarogue.collision;


import javarogue.level.Level;
import javarogue.objects.GameObject;
import javarogue.objects.ObjectFactory;
import javarogue.objects.ObjectType;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

/**
 *	Class that, given a level, builds the matrixes of gameObjects and enemies.
 */
public class ObjectEnemyMatrix {

	private final Level level;
	private Matrix<GameObject>objectMatrix;
	private final ObjectFactory objectFactory;
	//private Matrix<Enemy> enemyMatrix;
	
	public ObjectEnemyMatrix(Level level) {
		this.level = level;
		this.objectFactory = new ObjectFactory();
		final Matrix<Tile> objectMap = this.level.getObjectMap();
		objectMap.doubleFor((i, j) -> {
			final Tile target = objectMap.get(i, j);
			if (target.equals(Tile.CHEST)) {
				this.objectMatrix.set(i, j, this.objectFactory.CreateObject(ObjectType.CHEST, new Position(i, j)));
			}
			else if (target.equals(Tile.DOOR_HORZ)) {
				this.objectMatrix.set(i, j, this.objectFactory.CreateObject(ObjectType.DOOR, new Position(i, j)));
			}
			else {
				this.objectMatrix.set(i, j, null);
			}
		});
		//TODO Populate enemyMatrix with enemies.
	}
	
	public Matrix<GameObject> getObjectMatrix(){
		return this.objectMatrix;
	}
	
	/*
	 * public Matrix<Enemy> getEnemyMatrix(){
	 * 		return this.enemyMatrix;
	 * }
	 */
}
