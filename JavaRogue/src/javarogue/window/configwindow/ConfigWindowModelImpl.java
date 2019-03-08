package javarogue.window.configwindow;

import javarogue.utility.Resolution;

public class ConfigWindowModelImpl implements ConfigWindowModel {

	private Resolution resolution;
	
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
