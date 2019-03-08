package javarogue.window.configwindow;

import javafx.scene.Scene;

public interface ConfigWindowView {

	/**
	 * 
	 * @return Config Window Scene
	 */
	public Scene getScene();
	
	public void setController(ConfigWindowController controller);
	
}
