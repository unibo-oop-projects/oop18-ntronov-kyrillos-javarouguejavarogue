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

/**
 * 
 * Implementation of the Controller.
 *
 */
public class ConfigWindowControllerImpl implements ConfigWindowController {

	private ConfigWindowModel model;
	private ConfigWindowView view;
	private Command startCommand;

	/**
	 * Empty Constructor.
	 */
	public ConfigWindowControllerImpl() {
	}

	@Override
	public ChangeListener<Resolution> getResolutionListListener() {
		//When selected, the selection is saved in the model.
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
		//When pressed, executes the passed Command, passing View as argument.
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
		// Automatically loads all the resolutions, expand Resolution enum as needed.
		return FXCollections.observableList(Arrays.asList(Resolution.values()));
	}

	@Override
	public void setModel(ConfigWindowModel model) {
		this.model = model;
	}

	@Override
	public void setView(ConfigWindowView view) {
		this.view = view;
	}

	@Override
	public void setStartButtonCommand(Command command) {
		this.startCommand = command;
	}

}
