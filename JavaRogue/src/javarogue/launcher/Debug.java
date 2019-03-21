package javarogue.launcher;

import javarogue.utility.Matrix;

public class Debug {

	public static void main(String... args) {
		//Test matrix
		Matrix<Integer> m = new Matrix<>(10, 10);
		m.fill(0);	
		for(int i = 0; i < m.getRows(); i++) {
			for(int j = 0; j < m.getCols(); j++) {
				if(j % 2 == 0) {
					m.set(i, j, 1);
				}
			}
		}
		m.doubleFor((i, j) -> {
			if(j % 2 == 0) {
				m.set(i, j, 2);
			}
		});
		System.out.println(m);
	}
}
