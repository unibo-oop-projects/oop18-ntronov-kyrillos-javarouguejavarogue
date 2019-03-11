package javarogue.window.gamewindow;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javarogue.config.Config;
import javarogue.tileengine.Tile;
import javarogue.tileengine.TileSet;

public class GameWindowViewImpl implements GameWindowView {

	private Stage stage;
	private TileSet tileSet = new TileSet("tileset.bmp");
	
	@Override
	public void setController(GameWindowController controller) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setStage(Stage stage) {
		this.stage = stage;
	}

	@Override
	public void open() {
		this.stage.setWidth(Config.resolutionWidth);
		this.stage.setHeight(Config.resolutionHeight);
		this.stage.setScene(this.buildScene());
		this.stage.setFullScreen(true);
		this.stage.setResizable(false);
		this.stage.show();
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}
	
	private Scene buildScene() {
		Canvas canvas = new Canvas(this.stage.getWidth(),this.stage.getHeight());
		GridPane pane = new GridPane();
		pane.add(canvas, 0, 0);
		Scene scene = new Scene(pane);
		return scene;
	}

}
