package javarogue.window.gamewindow;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.VBox;
import javarogue.utility.Resolution;

public class GameWindowViewImpl implements GameWindowView {

	private Scene scene;

	/**
	 * Build a game view stage with provided resolution and in fullscreen.
	 * @param resolution
	 */
	public GameWindowViewImpl(Resolution resolution) {
		
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}
	
	@Override
	public void render() {
		//TODO rendering fucntion
	}
	
	private Scene makeScene() {
		Canvas gameRender = new Canvas();
		VBox root = new VBox(gameRender);
		return new Scene(root);
	}

}
