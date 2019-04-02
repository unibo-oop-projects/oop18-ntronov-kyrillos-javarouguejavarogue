package javarogue.testingpackage;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import javarogue.behaviourmodules.Direction;
import javarogue.behaviourmodules.MovableImpl;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class MovementTest {

	private MovableImpl movementTest;
	private Matrix<Integer> matrixTest;
	
	@Test
	public void testNonOutOfBounds() {
		this.matrixTest = new Matrix<Integer>(5, 5);
		this.matrixTest.fill(1);
		this.movementTest = new MovableImpl(matrixTest, new Position(0, 0));
		//this.movementTest.setPosition(0, 0);
		this.movementTest.changePosition(Direction.NORTH);
		assertTrue(this.movementTest.getPosition().equals(new Position(0, 0)));
		this.movementTest.changePosition(Direction.WEST);
		assertTrue(this.movementTest.getPosition().equals(new Position(0, 0)));
		this.movementTest.setPosition(5, 5);
		this.movementTest.changePosition(Direction.SOUTH);
		assertTrue(this.movementTest.getPosition().equals(new Position(5, 5)));
		this.movementTest.changePosition(Direction.EAST);
		assertTrue(this.movementTest.getPosition().equals(new Position(5, 5)));
	}
}
