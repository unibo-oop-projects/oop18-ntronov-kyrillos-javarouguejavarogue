package javarogue.launcher;

import javafx.application.Application;
import javafx.stage.Stage;
import javarogue.config.ConfigView;
import javarogue.generation.DebugGeneration;
import javarogue.generation.DungeonFactory;
import javarogue.generation.DungeonFactoryImpl;
import javarogue.tileengine.Tile;
import javarogue.utility.Command;
import javarogue.utility.Matrix;
import javarogue.window.configwindow.ConfigWindowController;
import javarogue.window.configwindow.ConfigWindowControllerImpl;
import javarogue.window.configwindow.ConfigWindowModel;
import javarogue.window.configwindow.ConfigWindowModelImpl;
import javarogue.window.configwindow.ConfigWindowView;
import javarogue.window.configwindow.ConfigWindowViewImpl;
import javarogue.window.gamewindow.GameWindowView;
import javarogue.window.gamewindow.GameWindowViewImpl;

/**
 * 
 * The entry point of the application. Launches a JavaFX application and handles
 * window to window messages.
 *
 */
public class Launcher extends Application {

	// TODO tmp config class implementation.
	private ConfigView config;

	// Entry point
	public static void main(String... args) {
		// Launch JavaFX application
		launch();
	}

	// TODO Decide what to do with PrimaryStage
	@Override
	public void start(Stage PrimaryStage) throws Exception {
		// Create a new Stage, the top-layer container in JavaFX, to show the config
		// window.
		Stage configStage = new Stage();
		// Launch the config window as the passed Stage
		launchConfig(configStage);
	}

	// Initialize MVC, set the scene in the passed stage
	private void launchConfig(Stage configStage) {
		// MVC init
		ConfigWindowController configController = new ConfigWindowControllerImpl();
		ConfigWindowModel configModel = new ConfigWindowModelImpl();
		ConfigWindowView configView = new ConfigWindowViewImpl();
		configController.setModel(configModel);
		configController.setView(configView);
		configView.setController(configController);
		configView.setStage(configStage);
		/*
		 * Define a Command with Lambda. The Command is passed as config's "Start"
		 * button behavior. Data is cast to ConfigView. TODO decide whether having a
		 * cast is worth it.
		 */
		Command startCommand = new Command() {

			@Override
			public void execute(Object data) {
				// TODO Add tilesize to config
				ConfigWindowView view = (ConfigWindowView) data;
				view.close();
				config = new ConfigView(configModel.getResolution(), 16);
				// Launch the Game Window in a new Stage.
				Stage gameStage = new Stage();
				launchGame(gameStage);
			}

		};
		configController.setStartButtonCommand(startCommand);
		// Finally, show the window.
		configView.open();
	}

	// TODO implement M and C.
	private void launchGame(Stage gameStage) {
		// MVC init
		GameWindowView gameView = new GameWindowViewImpl();
		gameView.setStage(gameStage);
		// Finally, show the window.
		gameView.open();
		//TODO TMP Debug and testing implementaion
				DebugGeneration gen = new DebugGeneration();
				DungeonFactory dungeons = new DungeonFactoryImpl();
				Matrix<Tile> matrix = dungeons.generateBurrows();
				gameView.drawMatrix(matrix);
	}

}
