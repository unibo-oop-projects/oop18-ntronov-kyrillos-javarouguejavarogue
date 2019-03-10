package javarogue.window.configwindow;

import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javarogue.utility.Command;
import javarogue.utility.Resolution;

public interface ConfigWindowController {

	public ChangeListener<Resolution> getResolutionListListener();

	public EventHandler<ActionEvent> getStartButtonListener();

	public ObservableList<Resolution> getResolutionList();

	public void setModel(ConfigWindowModel model);
	
	public void setView(ConfigWindowView view);
	
	public void setStartButtonCommand(Command command);
		
}
