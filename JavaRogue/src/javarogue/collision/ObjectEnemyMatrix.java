package javarogue.collision;


import java.util.Optional;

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
	private Matrix<Optional<GameObject>> objectMatrix;
	private final ObjectFactory objectFactory;
	//private Matrix<Enemy> enemyMatrix;
	
	public ObjectEnemyMatrix(Level level) {
		this.level = level;
		this.objectFactory = new ObjectFactory();
		final Matrix<Tile> objectMap = this.level.getObjectMap();
		objectMap.doubleFor((i, j) -> {
			final Tile target = objectMap.get(i, j);
			if (target.equals(Tile.CHEST)) {
				this.objectMatrix.set(i, j, Optional.of(this.objectFactory.CreateObject(ObjectType.CHEST, new Position(i, j))));
			}
			else if (target.equals(Tile.DOOR_HORZ)) {
				this.objectMatrix.set(i, j, Optional.of(this.objectFactory.CreateObject(ObjectType.DOOR, new Position(i, j))));
			}
			else {
				this.objectMatrix.set(i, j, Optional.empty());
			}
		});
		//TODO Populate enemyMatrix with enemies.
	}
	
	/**
	 * Constructor for test purposes, instead of needing a level needs a Matrix<Tile>.
	 * @param matrix the matrix given,
	 */
	public ObjectEnemyMatrix(Matrix<Tile> matrix) {
		this.level = new Level(0);
		this.objectFactory = new ObjectFactory();
		final Matrix<Tile> objectMap = matrix;
		this.objectMatrix = new Matrix<Optional<GameObject>>(matrix.getRows(), matrix.getCols());
		/*matrix.doubleFor((i, j) -> {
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
		});*/
		for (int i = 0; i < matrix.getRows(); i++) {
			for (int j = 0; j < matrix.getCols(); j++) {
				final Tile target = objectMap.get(i, j);
				if (target.equals(Tile.CHEST)) {
					this.objectMatrix.set(i, j, Optional.of(this.objectFactory.CreateObject(ObjectType.CHEST, new Position(i, j))));
				}
				else if (target.equals(Tile.DOOR_HORZ)) {
					this.objectMatrix.set(i, j, Optional.of(this.objectFactory.CreateObject(ObjectType.DOOR, new Position(i, j))));
				}
				else {
					this.objectMatrix.set(i, j, Optional.empty());
				}
			}
		}
		//TODO Populate enemyMatrix with enemies.
	}
	public Matrix<Optional<GameObject>> getObjectMatrix(){
		return this.objectMatrix;
	}
	
	/*
	 * public Matrix<Enemy> getEnemyMatrix(){
	 * 		return this.enemyMatrix;
	 * }
	 */
}
