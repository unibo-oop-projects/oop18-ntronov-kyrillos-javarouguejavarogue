package javarogue.window.configwindow;

import javarogue.utility.Resolution;

/**
 * 
 * Implementation of the Model.
 *
 */
public class ConfigWindowModelImpl implements ConfigWindowModel {

	private Resolution resolution;

	/**
	 * Empty Constructor.
	 */
	public ConfigWindowModelImpl() {
	}

	@Override
	public Resolution getResolution() {
		return this.resolution;
	}

	@Override
	public void setResolution(Resolution resolution) {
		this.resolution = resolution;
	}

}
