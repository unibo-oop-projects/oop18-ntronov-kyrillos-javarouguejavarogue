package javarogue.window.gamewindow;

import javax.swing.event.HyperlinkEvent.EventType;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javarogue.config.ConfigView;
import javarogue.generation.DungeonFactory;
import javarogue.generation.DungeonFactoryImpl;
import javarogue.tileengine.Tile;
import javarogue.tileengine.TileSet;
import javarogue.utility.Matrix;

public class GameWindowViewImpl implements GameWindowView {

	private Stage stage;
	private GraphicsContext graphics;
	//TODO TEMPORARY implementaion
	private TileSet tileSet = new TileSet("res/tileset_1.png");
	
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
		this.stage.setWidth(ConfigView.resolutionWidth);
		this.stage.setHeight(ConfigView.resolutionHeight);
		this.stage.setScene(this.buildScene());
		this.stage.setResizable(false);
		this.stage.show();
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub

	}

	private Scene buildScene() {
		Canvas canvas = new Canvas(this.stage.getWidth(), this.stage.getHeight());
		this.graphics = canvas.getGraphicsContext2D();
		GridPane pane = new GridPane();
		pane.add(canvas, 0, 0);
		Scene scene = new Scene(pane);
		//TODO DBG FUNCTION
		DungeonFactory gen = new DungeonFactoryImpl();
		scene.setOnKeyPressed(e ->{
			this.drawMatrix(gen.generateSewersTiles());
			this.drawMatrix(gen.generateSewersObjects());
		});
		return scene;
	}

	@Override
	public void drawMatrix(Matrix<Tile> matrix) {
		double scale = ConfigView.renderScale;
		for (int i = 0; i < matrix.getRows(); i++) {
			for (int j = 0; j < matrix.getRows(); j++) {
				this.graphics.drawImage(tileSet.getTile(matrix.get(i, j)), j * ConfigView.tileSize * scale,
						i * ConfigView.tileSize * scale, ConfigView.tileSize * scale, ConfigView.tileSize * scale);
			}
		}
	}

}
