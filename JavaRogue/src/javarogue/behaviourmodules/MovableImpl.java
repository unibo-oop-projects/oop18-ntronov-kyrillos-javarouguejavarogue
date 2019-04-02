package javarogue.behaviourmodules;
/**
 * Class that implements the interface Movable. Spawns in a random position of a matrix.
 */
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class MovableImpl implements Movable {

	private final Matrix<Integer> movementMatrix;
	private Position currentPositon;
	//private final Random rng;
	
	public MovableImpl(Matrix<Integer> matrix, Position beginPosition) {
		// TODO Auto-generated constructor stub
		this.movementMatrix = matrix;
		this.currentPositon = beginPosition;
		/*this.rng = new Random();
		this.currentPositon = new Position(rng.nextInt(movementMatrix.getRows()), rng.nextInt(movementMatrix.getCols()))*/
	}

	@Override
	public void changePosition(Direction direction) {
		// TODO Auto-generated method stub
		//check that doesn't go out of bounds
		if (currentPositon.getX() + direction.getRow() > movementMatrix.getRows() ||
				currentPositon.getY() + direction.getColumn() > movementMatrix.getCols() ||
				currentPositon.getX() + direction.getRow() < 0 ||
				currentPositon.getY() + direction.getColumn() < 0) {
			return;
		} 
		// check that doesn't move in a non available position
		if (this.movementMatrix.get(this.currentPositon.getX() + direction.getRow(), this.currentPositon.getY() + direction.getColumn()) == 0) {
			return;
		}
		this.currentPositon = new Position(this.currentPositon.getX() + direction.getRow(), this.currentPositon.getY() + direction.getColumn());
	}

	@Override
	public Position getPosition() {
		// TODO Auto-generated method stub
		return this.currentPositon;
	}
	/**
	 * Method that sets a position as the current
	 * @param row
	 * @param cols
	 */
	public void setPosition(int row, int cols) {
		this.currentPositon = new Position(row, cols);
	}

}
