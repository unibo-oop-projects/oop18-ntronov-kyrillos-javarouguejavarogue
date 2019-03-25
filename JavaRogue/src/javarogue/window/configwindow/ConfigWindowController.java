package javarogue.window.configwindow;

import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javarogue.utility.Command;
import javarogue.utility.Resolution;

/**
 * 
 * Controller of the Config window. The main function of the controller is to
 * define behavior of the selections that update the model required to build
 * Config.
 *
 */

//TODO change handlers to commands! Then add Javadoc.
public interface ConfigWindowController {


	public ChangeListener<Resolution> getResolutionListListener();

	public EventHandler<ActionEvent> getStartButtonListener();

	public ObservableList<Resolution> getResolutionList();

	public void setModel(ConfigWindowModel model);

	public void setView(ConfigWindowView view);

	public void setStartButtonCommand(Command command);

}
