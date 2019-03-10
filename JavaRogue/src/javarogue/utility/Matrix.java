package javarogue.utility;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class Matrix<X> implements Iterable<X> {
	
	private List<List<X>> matrix;
	private int rows;
	private int cols;

	/**
	 * Makes a rows x cols matrix and initializes elements to null
	 * 
	 * @param rows
	 * @param cols
	 */
	public Matrix(int rows, int cols) {
		this.matrix = new ArrayList<List<X>>();
		this.rows = rows;
		this.cols = cols;
		this.initialise(rows, cols);
	}

	public X get(int i, int j) {
		try {
			return this.matrix.get(i).get(j);
		} catch(IndexOutOfBoundsException e) {
			e.printStackTrace();
			return null;
		}				
	}
	public void set(int i, int j, X element) {
		try {
			this.matrix.get(i).set(j, element);
		} catch(IndexOutOfBoundsException e) {
			e.printStackTrace();
		}			
	}
	
	public void fill(X filler) {
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				this.set(i, j, filler);
			}
		}
	}

	public Iterator<X> iterator() {
		return new Iterator<X>() {

			int r = 0;
			Iterator<X> currentIt = matrix.get(0).iterator();
			
			@Override
			public boolean hasNext() {
				if(r < rows - 1) {
					return true;
				} else {
					return currentIt.hasNext();
				}
			}

			@Override
			public X next() {
				if(currentIt.hasNext()) {
					return currentIt.next();
				} else if(r < rows - 1){
					r++;
					currentIt = matrix.get(r).iterator();
					return currentIt.next();
				} else {
					throw new NoSuchElementException();
				}
			}
			
		};
	}

	public int getRows() {
		return this.cols;
	}

	public int getCols() {
		return this.rows;
	}
	
	@Override
	public String toString() {
		String out = "";
		for(int i = 0; i < rows; i++) {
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
	
	private void initialise(int rows, int cols) {
		for(int i = 0; i < rows; i++) {
			this.matrix.add(i, new ArrayList<>(cols));
			for(int j = 0; j < cols; j++) {
				this.matrix.get(i).add(null);
			}
		}
	}	
}
