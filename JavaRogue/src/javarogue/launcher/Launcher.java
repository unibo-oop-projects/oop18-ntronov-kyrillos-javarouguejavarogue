package javarogue.launcher;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javarogue.window.configwindow.ConfigWindowController;
import javarogue.window.configwindow.ConfigWindowControllerImpl;
import javarogue.window.configwindow.ConfigWindowModel;
import javarogue.window.configwindow.ConfigWindowModelImpl;
import javarogue.window.configwindow.ConfigWindowView;
import javarogue.window.configwindow.ConfigWindowViewImpl;

public class Launcher extends Application {
	
	public static void main(String... args) {	
		Thread gameLoop = new Thread(new GameLoop());
		gameLoop.start();
		launch();
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.setScene(this.getSceneConfig());
		primaryStage.show();
	}
	
	private Scene getSceneConfig() {
		//TODO make this better
		ConfigWindowController configController = new ConfigWindowControllerImpl();
		ConfigWindowModel configModel = new ConfigWindowModelImpl();
		ConfigWindowView configView = new ConfigWindowViewImpl();
		configController.setModel(configModel);
		configView.setController(configController);
		return configView.getScene();
	}
		
}
