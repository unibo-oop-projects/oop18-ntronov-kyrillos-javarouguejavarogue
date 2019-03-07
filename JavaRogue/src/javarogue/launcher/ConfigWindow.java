package javarogue.launcher;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javarogue.utility.Resolution;

public interface ConfigWindow {

	/**
	 * 
	 * @return Config Window Stage
	 */
	public Stage getStage();
	
	/**
	 * 
	 * @return Selected Resolution
	 */
	public Resolution getResolutuon();
	
}
