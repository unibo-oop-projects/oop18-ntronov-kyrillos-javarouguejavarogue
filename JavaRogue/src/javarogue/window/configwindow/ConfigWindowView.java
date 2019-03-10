package javarogue.window.configwindow;

import javafx.stage.Stage;

public interface ConfigWindowView {
	
	public void setController(ConfigWindowController controller);
	
	public void setStage(Stage stage);
	
	public void open();
	
	public void close();

}
