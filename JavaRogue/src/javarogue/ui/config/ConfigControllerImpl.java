package javarogue.ui.config;

import java.util.Arrays;
import java.util.List;

import javarogue.utility.Resolution;

public class ConfigControllerImpl implements ConfigController {

	private ConfigModel model;
	
	@Override
	public void setModel(ConfigModel model) {
		this.model = model;
	}

	@Override
	public List<Resolution> getResolutionList() {
		return Arrays.asList(Resolution.values());
	}

	@Override
	public void saveResolution(Resolution resolution) {
		this.model.setResolution(resolution);
	}

	@Override
	public boolean launchGame() {
		// TODO Auto-generated method stub
		return false;
	}

}
