package javarogue.utility;

/**
 * 
 * Functional Interface that can be used with lambda-expressions. Provides an
 * implementation of the Command design pattern, allows for a block of code to
 * be passed between encapsulated modules.
 *
 */
public interface Command {

	/**
	 * Executes the defined code sequence.
	 * 
	 * @param data is the passed argument. It can be cast to the appropriate class,
	 *             but the responsibility of the cast is on the user who
	 *             implements the method.
	 */
	public void execute(Object data);

}
