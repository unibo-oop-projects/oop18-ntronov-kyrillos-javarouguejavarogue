package javarogue.window.configwindow;

import java.util.Arrays;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javarogue.utility.Command;
import javarogue.utility.Resolution;

public class ConfigWindowControllerImpl implements ConfigWindowController {

	private ConfigWindowModel model;
	private ConfigWindowView view;
	private Command startCommand;

	public ConfigWindowControllerImpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public ChangeListener<Resolution> getResolutionListListener() {
		return new ChangeListener<Resolution>() {

			@Override
			public void changed(ObservableValue<? extends Resolution> observable, Resolution oldValue,
					Resolution newValue) {
				model.setResolution(newValue);
			}

		};
	}

	@Override
	public EventHandler<ActionEvent> getStartButtonListener() {
		return new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent event) {
				if(model.getResolution() != null) {
					startCommand.execute(view);
				}			
			}

		};
	}

	@Override
	public ObservableList<Resolution> getResolutionList() {
		return FXCollections.observableList(Arrays.asList(Resolution.values()));
	}

	@Override
	public void setModel(ConfigWindowModel model) {
		this.model = model;
	}

	public void setView(ConfigWindowView view) {
		this.view = view;
	}

	@Override
	public void setStartButtonCommand(Command command) {
		this.startCommand = command;
	}

}
