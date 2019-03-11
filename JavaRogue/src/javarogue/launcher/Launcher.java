package javarogue.launcher;

import javafx.application.Application;
import javafx.stage.Stage;
import javarogue.config.Config;
import javarogue.utility.Command;
import javarogue.utility.Resolution;
import javarogue.window.configwindow.ConfigWindowController;
import javarogue.window.configwindow.ConfigWindowControllerImpl;
import javarogue.window.configwindow.ConfigWindowModel;
import javarogue.window.configwindow.ConfigWindowModelImpl;
import javarogue.window.configwindow.ConfigWindowView;
import javarogue.window.configwindow.ConfigWindowViewImpl;
import javarogue.window.gamewindow.GameWindowView;
import javarogue.window.gamewindow.GameWindowViewImpl;

public class Launcher extends Application {

	private Config config;

	public static void main(String... args) {
		launch();
	}

	// TODO Implements launching sequence better
	@Override
	public void start(Stage PrimaryStage) throws Exception {
		Stage configStage = new Stage();
		launchConfig(configStage);
	}

	private void launchConfig(Stage configStage) {
		ConfigWindowController configController = new ConfigWindowControllerImpl();
		ConfigWindowModel configModel = new ConfigWindowModelImpl();
		ConfigWindowView configView = new ConfigWindowViewImpl();
		configController.setModel(configModel);
		Command startCommand = new Command() {

			@Override
			public void execute(Object data) {
				//TODO Add tilesize to config
				ConfigWindowView view = (ConfigWindowView) data;
				view.close();
				config = new Config(configModel.getResolution(), 16);
				Stage stage = new Stage();
				launchGame(stage);
			}

		};
		configController.setStartButtonCommand(startCommand);
		configController.setView(configView);
		configView.setController(configController);
		configView.setStage(configStage);
		configView.open();
	}

	private void launchGame(Stage gameStage) {
		GameWindowView gameView = new GameWindowViewImpl();
		gameView.setStage(gameStage);
		gameView.open();
	}

}
