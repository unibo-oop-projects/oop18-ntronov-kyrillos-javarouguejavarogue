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
	private Position currentPosition;
	
	public MovableImpl(Matrix<Tile> matrix, Position beginPosition) {
		this.movementMatrix = matrix;
		this.currentPosition = beginPosition;
		/*this.rng = new Random();
		this.currentPositon = new Position(rng.nextInt(movementMatrix.getRows()), rng.nextInt(movementMatrix.getCols()))*/
	}

	@Override
	public void changePosition(Direction direction) {
	    final Position futurePosition = direction.newPos(this.currentPosition);
		if (this.movementMatrix.get(futurePosition.getX(), futurePosition.getY()).equals(Tile.FLOOR)) {
			this.currentPosition = futurePosition;
		}
	}

	@Override
	public Position getPosition() {
		return this.currentPosition;
	}
	/**
	 * Sets a position as the current
	 * @param row
	 * @param cols
	 */
	public void setPosition(int row, int cols) {
		this.currentPosition = new Position(row, cols);
	}

}
