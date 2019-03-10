package javarogue.config;

import javarogue.utility.Resolution;

public class Config {

	public static int resolutionWidth = -1;
	public static int resolutionHeight = -1;
	//TODO Add tilesize to config
	public static int tileSize = -1;
	
	public Config(Resolution resolution, int tileSize) {
		Config.resolutionWidth = resolution.getWidth();
		Config.resolutionHeight = resolution.getHeight();
		Config.tileSize = tileSize;
	}

}
