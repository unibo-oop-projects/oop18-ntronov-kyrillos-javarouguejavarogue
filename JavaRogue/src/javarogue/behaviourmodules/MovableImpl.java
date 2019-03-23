package javarogue.behaviourmodules;
import java.util.Random;

/**
 * Class that implements the interface Movable. Spawns in a random position of a matrix.
 */
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class MovableImpl implements Movable {

	private final Matrix<Integer> movementMatrix;
	private Position currentPositon;
	private final Random rng;
	
	public MovableImpl(Matrix<Integer> matrix) {
		// TODO Auto-generated constructor stub
		this.movementMatrix = matrix;
		this.rng = new Random();
		this.currentPositon = new Position(rng.nextInt(movementMatrix.getRows()), rng.nextInt(movementMatrix.getCols()));
	}

	@Override
	public void changePosition(Direction direction) {
		// TODO Auto-generated method stub
		if (currentPositon.getX() + direction.getRow() > movementMatrix.getRows() ||
				currentPositon.getY() + direction.getColumn() > movementMatrix.getCols()) {
			return;
		} 
		this.currentPositon = new Position(this.currentPositon.getX() + direction.getRow(), this.currentPositon.getY() + direction.getRow());
	}

	@Override
	public Position getPosition() {
		// TODO Auto-generated method stub
		return this.currentPositon;
	}

}
