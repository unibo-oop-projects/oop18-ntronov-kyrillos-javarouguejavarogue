package javarogue.launcher;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javarogue.utility.Resolution;
import javafx.scene.control.Button;

public class ConfigWindowImpl implements ConfigWindow {

	private Stage stage;
	private Text selection;
	
	private Resolution resolution;
	
	public ConfigWindowImpl() {
		//Make GridPane
		GridPane root = new GridPane();
		root.setAlignment(Pos.CENTER);
		root.setHgap(10);
		root.setVgap(10);
		root.setPadding(new Insets(25, 25, 25, 25));
		//Make title
		Text title = new Text("Select Resolution");
		title.setFont(Font.font("Tahoma", 20));
		root.add(title, 0, 0);
		//Make selection
		this.selection = new Text("Current Resolution: ");
		root.add(selection, 0, 1);
		//Make Resolution List
		ListView<Resolution> list = new ListView<>();
		list.getSelectionModel().selectedItemProperty().addListener(l -> {
			this.resolution = list.getSelectionModel().getSelectedItem();
			this.selection.setText("Current Resolution: " + this.resolution);
		});
		//TODO add all resolutions, Possibly with a loop
		list.setItems(FXCollections.observableArrayList(Resolution.FHD));
		list.setOnMouseClicked(e -> {
			
		});
		root.add(list, 0, 2);
		//Make start button
		Button button = new Button("Start");
		button.setPrefWidth(300);
		button.setOnAction(e -> {
			
		});
		root.add(button, 0, 3);
		//Set Scene
		Scene view = new Scene(root, 300, 400);
		this.stage = new Stage();
		this.stage.setScene(view);
	}
	
	@Override
	public Stage getStage() {
		return this.stage;
	}

	@Override
	public Resolution getResolutuon() {
		return this.resolution;
	}

	
}
