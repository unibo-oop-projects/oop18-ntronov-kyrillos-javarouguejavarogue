package javarogue.window.gamewindow;

import javafx.stage.Stage;

public interface GameWindowView {

	public void setController(GameWindowController controller);

	public void setStage(Stage stage);

	public void open();

	public void close();

	
}
