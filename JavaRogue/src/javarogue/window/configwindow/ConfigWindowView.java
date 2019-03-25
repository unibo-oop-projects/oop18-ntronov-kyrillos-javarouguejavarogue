package javarogue.window.configwindow;

import javafx.stage.Stage;

/**
 * 
 * View of the configuration window. Handles opening and closing of the configuration window
 * and drawing the selection components.
 *
 */
public interface ConfigWindowView {

	/**
	 * Link the controller. Must be called in order to function.
	 * 
	 * @param controller A controller to link.
	 */
	public void setController(ConfigWindowController controller);

	/**
	 * 
	 * @param stage The stage of the config window.
	 */
	public void setStage(Stage stage);

	/**
	 * Shows the config window stage.
	 */
	public void open();

	/**
	 * Closes the config stage.
	 */
	public void close();

}
