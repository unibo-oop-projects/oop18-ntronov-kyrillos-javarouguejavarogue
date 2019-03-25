package javarogue.ui.game;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javarogue.config.ConfigGraphics;
import javarogue.level.Level;
import javarogue.tileengine.Tile;
import javarogue.tileengine.TileSet;
import javarogue.utility.Matrix;

public class GameViewImpl implements GameView {

	private GameController controller;
	private GraphicsContext graphics;
	private Stage stage;
	
	@Override
	public void setController(GameController controller) {
		this.controller = controller;
	}

	@Override
	public void render() {
		Level level;
		if(!this.controller.getCurrentLevel().isPresent()) {
			throw new IllegalStateException("Cannot render non-existing level!");
		} else {
			level = this.controller.getCurrentLevel().get();
		}
		this.drawMatrix(level.getTileMap(), level.getTileSet());
		this.drawMatrix(level.getObjectMap(), level.getTileSet());
	}

	@Override
	public void open() {
		this.stage = new Stage();
		this.stage.setScene(this.buildScene());
		this.stage.show();
	}

	@Override
	public void close() {
		this.stage.close();
	}
	
	private Scene buildScene() {
		Canvas canvas = new Canvas(ConfigGraphics.resolutionWidth, ConfigGraphics.resolutionHeight);
		this.graphics = canvas.getGraphicsContext2D();
		GridPane pane = new GridPane();
		pane.add(canvas, 0, 0);
		// TODO tmp implementation
		Scene scene = new Scene(pane);
		scene.setOnKeyPressed(e -> {
			controller.generateLevel(0);
			System.out.println(controller.getCurrentLevel());
			this.render();
		});
		return scene;
	}
	
	private void drawMatrix(Matrix<Tile> matrix, TileSet tileset) {
		double scale = ConfigGraphics.renderScale;
		for (int i = 0; i < matrix.getRows(); i++) {
			for (int j = 0; j < matrix.getRows(); j++) {
				this.graphics.drawImage(tileset.getTile(matrix.get(i, j)), j * ConfigGraphics.tileSize * scale,
						i * ConfigGraphics.tileSize * scale, ConfigGraphics.tileSize * scale, ConfigGraphics.tileSize * scale);
			}
		}
	}
	
}
