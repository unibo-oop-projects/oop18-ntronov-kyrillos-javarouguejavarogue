package javarogue.launcher;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {
	
	public static void main(String... args) {
		// launch the main application
		launch(args);
	}
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		ConfigWindow config = new ConfigWindowImpl();
		config.getStage().show();
	}

}
