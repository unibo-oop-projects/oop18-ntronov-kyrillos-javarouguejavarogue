package javarogue.window.configwindow;

import javarogue.utility.Resolution;

public interface ConfigWindowModel {

	/**
	 * 
	 * @return Selected Resolution
	 */
	public Resolution getResolution();
	
	public void setResolution(Resolution resolution);
		
}
