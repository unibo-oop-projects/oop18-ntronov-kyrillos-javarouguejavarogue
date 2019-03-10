package javarogue.launcher;

import java.util.Scanner;

public class GameLoop implements Runnable {

	public GameLoop() {

	}

	@Override
	public void run() {
		while (true) {
			handleInput();
			updateModel();
		}
	}

	private void handleInput() {
		// TODO implement syncronization?
		System.out.println("Waiting for input...");
		Scanner sc = new Scanner(System.in);
		sc.nextLine();
	}

	private void updateModel() {
		System.out.println("Model Updated");
	}
}
