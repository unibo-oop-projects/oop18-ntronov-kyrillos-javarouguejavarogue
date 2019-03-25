package javarogue.ui.config;

import java.util.Arrays;
import java.util.List;

import javarogue.config.ConfigGraphics;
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
		if (this.checkValidConfig()) {
			// Build config
			new ConfigGraphics(this.model.getResolution().get(), 16, 0.75);
			// launch game window
			return true;
		} else {
			return false;
		}
	}

	private boolean checkValidConfig() {
		boolean valid = true;
		if (!this.model.getResolution().isPresent()) {
			valid = false;
		}
		return valid;
	}

}
