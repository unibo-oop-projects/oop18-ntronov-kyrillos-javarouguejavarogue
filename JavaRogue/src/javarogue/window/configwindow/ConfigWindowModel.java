package javarogue.window.configwindow;

import javarogue.utility.Resolution;

/**
 * 
 * Model of the config window. Saves the selected config options.
 *
 */
public interface ConfigWindowModel {

	/**
	 * 
	 * @return Returns the saved Resolution
	 */
	public Resolution getResolution();

	/**
	 * 
	 * @param resolution Saves the resolution.
	 */
	public void setResolution(Resolution resolution);

}
