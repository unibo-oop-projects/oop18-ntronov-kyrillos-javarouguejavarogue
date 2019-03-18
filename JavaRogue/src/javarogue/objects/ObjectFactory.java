package javarogue.objects;

/**
 * A factory to create game objects.
 */
public class ObjectFactory {
	
	private static ObjectFactory _instance = null;
	
	/**
	 * 
	 * @return The current instance of the ObjectFactory
	 */
	public static ObjectFactory GetInstance() {
		if(_instance == null) {
			_instance = new ObjectFactory();
		}
		
		return _instance;
	}
	
	/**
	 * Creates a new GameObject
	 * @param type The type of the object to create
	 * @return The object
	 */
	public GameObject CreateObject(ObjectTypes type) {
		
		GameObject obj = null;
		
		switch(type) {
		case DOOR:
			break;
		case CHEST:
			break;
		default:
				break;
		}
		
		return obj;
	}
}
