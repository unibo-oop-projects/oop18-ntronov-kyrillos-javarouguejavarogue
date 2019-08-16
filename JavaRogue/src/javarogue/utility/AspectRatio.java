package javarogue.utility;

/**
 * <h1>AspectRatio</h1>
 * 
 * Represents screen aspect ratio.
 */
public enum AspectRatio {

	SIXTEEN_NINE(16, 9),	
	FOUR_THREE(4, 3);
	
	private int horizontal;
	private int vertical;
	
	private AspectRatio(int horizontal, int vertical) {
		this.horizontal = horizontal;
		this.vertical = vertical;
	}
	
	/**
	 * 
	 * @return horizontal proportion
	 */
	public int getHorizontal() {
		return this.horizontal;
	}
	
	/**
	 * 
	 * @return vertical proportion
	 */
	public int getVertical() {
		return this.vertical;
	}
}
