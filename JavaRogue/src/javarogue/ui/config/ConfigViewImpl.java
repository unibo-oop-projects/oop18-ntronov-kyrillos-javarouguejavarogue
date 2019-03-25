package javarogue.ui.config;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javarogue.utility.Resolution;

public class ConfigViewImpl implements ConfigView {

	private ConfigController controller;
	private Stage stage;
	
	public ConfigViewImpl() {
		this.stage = new Stage();
	}
	
	@Override
	public void setController(ConfigController controller) {
		this.controller = controller;
	}

	@Override
	public void open() {
		this.stage.setScene(this.buildScene());
		this.stage.show();
	}

	@Override
	public void close() {
		this.stage.close();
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
		list.setItems(FXCollections.observableArrayList(controller.getResolutionList()));
		list.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Resolution>() {
			@Override
			public void changed(ObservableValue<? extends Resolution> observable, Resolution oldValue, Resolution newValue) {
				controller.saveResolution(newValue);
			}
		});
		root.add(list, 0, 2);
		// Make start button
		Button button = new Button("Start");
		button.setPrefWidth(300);
		button.setOnAction(new EventHandler<ActionEvent>() {		
			@Override
			public void handle(ActionEvent action) {
				if(!controller.launchGame()) {
					Alert alert = new Alert(AlertType.INFORMATION);
					alert.setTitle("Warning!");
					alert.setHeaderText(null);
					alert.setContentText("Please, select all the options.");
					alert.showAndWait();
				} else {
					close();
				}
			}
		});
		root.add(button, 0, 3);
		// Set Scene
		return new Scene(root, 300, 400);
	}

}
