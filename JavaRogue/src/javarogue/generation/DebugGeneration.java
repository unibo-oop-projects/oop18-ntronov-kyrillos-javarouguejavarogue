package javarogue.generation;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

//Temporary class for testing and debug purposes, use as needed.
public class DebugGeneration {

	public Matrix<Tile> getDebugMatrix() {
		Matrix<Tile> m = new Matrix<Tile>(100, 100);
		m.fill(Tile.DEBUG);
		return m;
	}
	
	public Matrix<Tile> getIncrementalMatrix(){
		Matrix<Tile> matrix = new Matrix<Tile>(100, 100);
		int k = 0;
		for(int i = 0; i < matrix.getRows(); i++) {
			for(int j = 0; j < matrix.getRows(); j++) {
				switch(k) {
				case 0: matrix.set(i, j, Tile.DEBUG);
					break;
				case 1: matrix.set(i, j, Tile.BLOCK_GREY);
					break;
				case 2: matrix.set(i, j, Tile.VOID);
					break;
				}
			}
			k = (k + 1) % 3;
		}
		return matrix;
	}

}
