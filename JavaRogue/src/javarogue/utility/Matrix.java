package javarogue.utility;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;

import javarogue.tileengine.Tile;

/**
 * 
 * A Collection type data container that represents a 2D matrix.
 *
 * @param <X> the type of the elements of the matrix.
 */
public class Matrix<X> implements Iterable<X> {

	private List<List<X>> matrix;
	private int rows;
	private int cols;

	/**
	 * Makes a rows * cols matrix and initializes elements to null
	 * 
	 * @param rows rows
	 * @param cols columns
	 */
	public Matrix(int rows, int cols) {
		this.matrix = new ArrayList<List<X>>();
		this.rows = rows;
		this.cols = cols;
		this.initialise(rows, cols);
	}
	
	/**
	 * Makes a rows * cols matrix and copies contents from the map
	 * @param rows rows
	 * @param cols cols
	 * @param map map with Position keys
	 */
	public Matrix(int rows, int cols, Map<Position, X> map) {
		super();
		for (Entry<Position, X> e : map.entrySet()) {
			this.set(e.getKey().getX(), e.getKey().getY(), e.getValue());
		}
	}

	/**
	 * Returns the element at the row i and column j. (Matrix[i][j])
	 * 
	 * @param i
	 * @param j
	 * @return
	 */
	public X get(int i, int j) {
		try {
			return this.matrix.get(i).get(j);
		} catch (IndexOutOfBoundsException e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Replaces the element at the row i and column j. (Matrix[i][j])
	 * 
	 * @param i
	 * @param j
	 * @return
	 */
	public void set(int i, int j, X element) {
		try {
			this.matrix.get(i).set(j, element);
		} catch (IndexOutOfBoundsException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Fills the whole matrix with the filler.
	 * 
	 * @param filler The element to fill the matrix with.
	 */
	public void fill(X filler) {
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				this.set(i, j, filler);
			}
		}
	}

	/**
	 * Returns the iterator that cycles each elements row per row.
	 */
	public Iterator<X> iterator() {
		return new Iterator<X>() {

			int r = 0;
			Iterator<X> currentIt = matrix.get(0).iterator();

			@Override
			public boolean hasNext() {
				if (r < rows - 1) {
					return true;
				} else {
					return currentIt.hasNext();
				}
			}

			@Override
			public X next() {
				if (currentIt.hasNext()) {
					return currentIt.next();
				} else if (r < rows - 1) {
					r++;
					currentIt = matrix.get(r).iterator();
					return currentIt.next();
				} else {
					throw new NoSuchElementException();
				}
			}
			
		};
	}

	/**
	 * 
	 * @return The number of rows of the matrix.
	 */
	public int getRows() {
		return this.cols;
	}

	/**
	 * 
	 * @return The number of cols of the matrix.
	 */
	public int getCols() {
		return this.rows;
	}

	@Override
	public String toString() {
		String out = "";
		for (int i = 0; i < rows; i++) {
			if(i > 0) {
				out = out.concat("\n");
			}
			for(int j = 0; j < cols; j++) {
				out = out.concat(this.get(i, j).toString());
				if(j != cols - 1) {
					out = out.concat(" ");
				}
			}
		}
		return out;
	}

	// Initialize the matrix by allocating each row's lists and fills them with null.
	private void initialise(int rows, int cols) {
		for (int i = 0; i < rows; i++) {
			this.matrix.add(i, new ArrayList<>(cols));
			for (int j = 0; j < cols; j++) {
				this.matrix.get(i).add(null);
			}
		}
	}
}
