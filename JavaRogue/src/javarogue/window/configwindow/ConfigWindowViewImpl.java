package javarogue.window.configwindow;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javarogue.utility.Resolution;

public class ConfigWindowViewImpl implements ConfigWindowView {

	private ConfigWindowController controller;
	private Scene scene;

	public ConfigWindowViewImpl() {
		
	}

	@Override
	public Scene getScene() {
		if(this.scene == null) {
			scene = this.buildScene();
		}
		return this.scene;
	}

	private Scene buildScene() {
		// Make GridPane
		GridPane root = new GridPane();
		root.setAlignment(Pos.CENTER);
		root.setHgap(10);
		root.setVgap(10);
		root.setPadding(new Insets(25, 25, 25, 25));
		// Make title
		Text title = new Text("Select Resolution");
		title.setFont(Font.font("Tahoma", 20));
		root.add(title, 0, 0);
		// Make Resolution List
		ListView<Resolution> list = new ListView<>();
		list.setItems(controller.getResolutionList());
		list.getSelectionModel().selectedItemProperty().addListener(this.controller.getResolutionListListener());
		root.add(list, 0, 2);
		// Make start button
		Button button = new Button("Start");
		button.setPrefWidth(300);
		button.setOnAction(e -> {
			this.controller.getStartButtonListener();
		});
		root.add(button, 0, 3);
		// Set Scene
		return new Scene(root, 300, 400);
	}

	@Override
	public void setController(ConfigWindowController controller) {
		this.controller = controller;
	}

}
