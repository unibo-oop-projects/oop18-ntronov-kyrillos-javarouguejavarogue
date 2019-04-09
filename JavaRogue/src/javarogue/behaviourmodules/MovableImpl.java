package javarogue.behaviourmodules;
import javarogue.tileengine.Tile;
import javarogue.utility.Direction;
/**
 * Class that implements the interface Movable. Spawns in a random position of a matrix.
 */
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class MovableImpl implements Movable {

	private final Matrix<Tile> movementMatrix;
	private Position currentPositon;
	
	public MovableImpl(Matrix<Tile> matrix, Position beginPosition) {
		this.movementMatrix = matrix;
		this.currentPositon = beginPosition;
		/*this.rng = new Random();
		this.currentPositon = new Position(rng.nextInt(movementMatrix.getRows()), rng.nextInt(movementMatrix.getCols()))*/
	}

	@Override
	public void changePosition(Direction direction) {
	}

	@Override
	public Position getPosition() {
		return this.currentPositon;
	}
	/**
	 * Sets a position as the current
	 * @param row
	 * @param cols
	 */
	public void setPosition(int row, int cols) {
		this.currentPositon = new Position(row, cols);
	}

}
