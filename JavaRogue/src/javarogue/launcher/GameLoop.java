package javarogue.launcher;

import java.util.Scanner;

public class GameLoop implements Runnable {
	
	private boolean configStateOver;

	@Override
	public void run() {
		this.configStateOver = true;
		this.gameLoop();
	}
	
	private void gameLoop() {
		while(true) {
			handleInput();
			updateModel();
			render();
		}
	}
	
	private void handleInput() {
		//TODO Implement Input Handling
		//Placeholder scanner
		System.out.println("Type exit to quit, anything to procede");
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		if(s.equals("exit")) {
			sc.close();
			System.exit(0);
		}
	}
	
	private void updateModel() {
		//TODO Implement Input Handling
		System.out.println("Model updated");
	}
	
	private void render() {
		//TODO implement game rendering
		if(this.configStateOver) {
			System.out.println("Rendered the game window");
		}
	}
	
	public void notifyConfigDone() {
		this.configStateOver = true;
	}

}
