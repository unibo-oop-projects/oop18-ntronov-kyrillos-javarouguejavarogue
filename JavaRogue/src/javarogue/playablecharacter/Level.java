package javarogue.playablecharacter;
/**
 * Interface that models the concept of level, that can grow up and, 
 * after adding a certain amount of experience, goes up.
 */
public interface Level {

	/**
	 * Method that
	 * @return the object's level
	 */
	public int getLevel();
	/**
	 * Method that
	 * @return the amount of total experience earned
	 */
	public int getExperience();
	/**
	 * Method that permits to add a certain amount of experience
	 * @param toAdd the experience to be added to the total
	 */
	public void addExperience(int toAdd);
	
}
