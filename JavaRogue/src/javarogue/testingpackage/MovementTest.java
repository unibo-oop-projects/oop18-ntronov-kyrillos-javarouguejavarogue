package javarogue.testingpackage;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.behaviourmodules.MovableImpl;
import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class MovementTest {

	private static final int SIZE = 5;
	private static final int TEST = 1;
	private MovableImpl movementTest;
	private Matrix<Tile> matrixTest;
	
	@Test
	public void testAcceptable() {
		this.matrixTest = new Matrix<Tile>(SIZE, SIZE);
		this.matrixTest.fill(Tile.FLOOR);
		this.matrixTest.set(TEST, TEST, Tile.WALL_E);
		//setting the current position in tiles neighboring the non-floor one
		this.movementTest = new MovableImpl(this.matrixTest, new Position(1, 0));
		this.movementTest.changePosition(Direction.DOWN);
		assertTrue(this.movementTest.getPosition().equals(new Position(1, 0)));
		this.movementTest.setPosition(0, 1);
		this.movementTest.changePosition(Direction.RIGHT);
		assertTrue(this.movementTest.getPosition().equals(new Position(0, 1)));
		this.movementTest.setPosition(2, 1);
		this.movementTest.changePosition(Direction.LEFT);
		assertTrue(this.movementTest.getPosition().equals(new Position(2, 1)));
		this.movementTest.setPosition(1, 2);
		this.movementTest.changePosition(Direction.UP);
		assertTrue(this.movementTest.getPosition().equals(new Position(1, 2)));
	}
}
