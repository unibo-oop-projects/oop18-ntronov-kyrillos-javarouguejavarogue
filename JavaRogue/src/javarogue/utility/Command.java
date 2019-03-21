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
	 * Executes the passed code sequence.
	 * 
	 * @param data Data is the argument passed by the receiver. It can be cast,
	 *             but the responsibility of the cast is on the user who
	 *             implements the method.
	 */
	public void execute(Object data);

}
