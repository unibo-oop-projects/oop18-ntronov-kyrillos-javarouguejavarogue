package javarogue.window.gamewindow;

import javafx.scene.Scene;

public interface GameWindowView {

	/**
	 * 
	 * @return stage representing the game view
	 */
	public Scene getScene();
	
	/**
	 * Renders model in the game view
	 */
	public void render();
	
}
