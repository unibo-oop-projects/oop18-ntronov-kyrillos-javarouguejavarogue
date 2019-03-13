package javarogue.window.gamewindow;

import javafx.stage.Stage;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public interface GameWindowView {

	public void setController(GameWindowController controller);

	public void setStage(Stage stage);

	public void open();

	public void close();
	
	//TODO TEMPORARY METHODS FOR DEBUG
	public void drawMatrix(Matrix<Tile> matrix);

}
