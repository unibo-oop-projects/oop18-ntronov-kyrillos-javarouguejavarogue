package javarogue.window.gamewindow;

import javafx.stage.Stage;
import javarogue.level.Level;
import javarogue.tileengine.TileSet;

public interface GameWindowView {

	public void setController(GameWindowController controller);

	public void setStage(Stage stage);

	public void open();

	public void close();
	
	public void drawLevel(Level level);

}
