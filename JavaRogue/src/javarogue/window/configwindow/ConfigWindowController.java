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

	/**
	 * 
	 * @return Returns the ChangeListener of the Resolution list, triggered by the
	 *         selection of an element in the list. The selection should be updated
	 *         in the model accordingly.
	 * 
	 */
	public ChangeListener<Resolution> getResolutionListListener();

	public EventHandler<ActionEvent> getStartButtonListener();

	public ObservableList<Resolution> getResolutionList();

	/**
	 * Link the model. Must be called in order to function.
	 * 
	 * @param model A model to link.
	 */
	public void setModel(ConfigWindowModel model);

	/**
	 * Link the view. Must be called in order to function.
	 * 
	 * @param view A view to link.
	 */
	public void setView(ConfigWindowView view);

	/**
	 * Sets the Command to be executed when the button is pressed.
	 * 
	 * @param command A Command to be executed when the button is pressed.
	 */
	public void setStartButtonCommand(Command command);

}
