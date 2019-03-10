package javarogue.config;

import javarogue.utility.Resolution;

public class Config {

	private int resolutionWidth;
	private int resolutionHeight;
	//TODO Add tilesize to config
	private int tileSize;
	
	public Config(Resolution resolution, int tileSize) {
		this.resolutionWidth = resolution.getWidth();
		this.resolutionHeight = resolution.getHeight();
		this.tileSize = tileSize;
	}
	
	public int getResolutionWidth() {
		return this.resolutionWidth;
	}
	
	public int getResolutionHeight() {
		return this.resolutionHeight;
	}
	
	public int getTileSize() {
		return this.tileSize;
	}
	
}
