package javarogue.launcher;

import javarogue.utility.Matrix;

public class Debug {

	public static void main(String... args) {
		//Test matrix
		Matrix<Integer> m = new Matrix<>(10, 10);
		m.fill(0);	
		m.doubleFor(1, m.getRows() - 1, 1, 1, m.getCols() - 1, 1,(i, j) -> {
			if(i % 2 == 0) {
				m.set(i, j, 1);
			}
		});
		System.out.println(m);
	}
	
}
