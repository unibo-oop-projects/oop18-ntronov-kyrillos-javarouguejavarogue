package javarogue.behaviourmodules;
/**
 * Enumeration for the 4 different cardinal directions.
 */
public enum Direction {
	NORTH(0, -1), 
	SOUTH(0, 1 ), 
	EAST(1, 0), 
	WEST(-1, 0);
	
	private final int row;
	private final int column;
	
	private Direction(int row, int column) {
		this.row = row;
		this.column = column;
	}
	/**
	 * Method that
	 * @return the row of the direction
	 */
	public int getRow() {
		return this.row;
	}
	/**
	 * Method that
	 * @return the column of the direction
	 */
	public int getColumn() {
		return this.column;
	}
	
	public String toString() {
		return "Moving " + this.name();
	}
}
