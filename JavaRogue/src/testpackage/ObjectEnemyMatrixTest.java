package testpackage;

import static org.junit.Assert.assertTrue;

import java.util.Optional;

import org.junit.Test;

import javarogue.collision.ObjectEnemyMatrix;
import javarogue.objects.ObjectType;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class ObjectEnemyMatrixTest {

	private ObjectEnemyMatrix test;
	
	@Test 
	public void testObjectMap(){
		final Matrix<Tile> testMatrix = new Matrix<Tile>(2, 2);
		testMatrix.set(0, 0, Tile.DOOR_HORZ);
		testMatrix.set(0, 1, Tile.ALPHA);
		testMatrix.set(1, 0, Tile.SHRINE);
		testMatrix.set(1, 1, Tile.CHEST);
		this.test = new ObjectEnemyMatrix(testMatrix);
		assertTrue(this.test.getObjectMatrix().get(0, 0).get().GetType().equals(ObjectType.DOOR));
		assertTrue(this.test.getObjectMatrix().get(1, 0).equals(Optional.empty()));
		assertTrue(this.test.getObjectMatrix().get(0, 1).equals(Optional.empty()));
		assertTrue(this.test.getObjectMatrix().get(1, 1).get().GetType().equals(ObjectType.CHEST));
	}
}
