package javarogue.window.configwindow;

import java.util.Arrays;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javarogue.utility.Resolution;

public class ConfigWindowControllerImpl implements ConfigWindowController {

	private ConfigWindowModel model;
	private boolean closeFlag;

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
				closeFlag = true;
			}
		};
	}

	@Override
	public ObservableList<Resolution> getResolutionList() {
		return FXCollections.observableList(Arrays.asList(Resolution.values()));
	}

	@Override
	public boolean getCloseFlag() {
		return this.closeFlag;
	}

	@Override
	public void setModel(ConfigWindowModel model) {
		this.model = model;
	}

}
