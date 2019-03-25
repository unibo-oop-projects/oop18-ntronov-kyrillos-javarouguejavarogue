package javarogue.window.gamewindow;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javarogue.config.ConfigGraphics;
import javarogue.generation.DungeonFactory;
import javarogue.generation.DungeonFactoryImpl;
import javarogue.level.Level;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class GameWindowViewImpl implements GameWindowView {

	private Stage stage;
	private GraphicsContext graphics;
	//TMP
	private Level level;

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
		this.stage.setWidth(ConfigGraphics.resolutionWidth);
		this.stage.setHeight(ConfigGraphics.resolutionHeight);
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
		scene.setOnKeyPressed(e -> {
			this.level.generate();
			this.drawLevel(this.level);
		});
		return scene;
	}

	@Override
	public void drawLevel(Level level) {
		this.level = level;
		this.drawMatrix(level.getTileMap(), level);
		this.drawMatrix(level.getObjectMap(), level);
	}

	private void drawMatrix(Matrix<Tile> matrix, Level level) {
		double scale = ConfigGraphics.renderScale;
		for (int i = 0; i < matrix.getRows(); i++) {
			for (int j = 0; j < matrix.getRows(); j++) {
				this.graphics.drawImage(level.getTileSet().getTile(matrix.get(i, j)), j * ConfigGraphics.tileSize * scale,
						i * ConfigGraphics.tileSize * scale, ConfigGraphics.tileSize * scale, ConfigGraphics.tileSize * scale);
			}
		}
	}

}
