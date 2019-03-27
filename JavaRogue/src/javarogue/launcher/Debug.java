package javarogue.launcher;

import javarogue.utility.Matrix;

public class Debug {

	public static void main(String... args) {
		//Test matrix
		Matrix<Integer> m = new Matrix<>(10, 10);
		m.doubleFor((i, j) -> {
			m.set(i, j, j);
		});
		System.out.println(m);
	}
}
