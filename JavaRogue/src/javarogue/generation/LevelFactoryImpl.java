package javarogue.generation;

import javarogue.level.BossLevel;
import javarogue.level.Level;
import javarogue.level.SimpleLevel;

/**
 * 
 * <h1>Level Factory</h1>
 * 
 * Implementation of LevelFactory.
 *
 */
public class LevelFactoryImpl implements LevelFactory {

	private long seed;
	
	/**
	 * <h1>LevelFactoryImpl</h1>
	 * Construct a level factory with a generation seed.
	 * @param seed generation seed
	 * @see Level
	 */
	public LevelFactoryImpl(long seed) {
		this.seed = seed;
	}
	
	@Override
	public Level generateSimpleLevel(int depth) {
		Level level = null;
		switch(depth) {
		case 0:
			level = new SimpleLevel(30, 8, this.seed);
			break;
		case 1:
			level = new SimpleLevel(40, 10, this.seed);
			break;
		case 2:
			level = new SimpleLevel(50, 12, this.seed);
			break;
		}
		level.generate();
		return level;
	}

	@Override
	public Level generateBossLevel() {
		Level level = new BossLevel();
		level.generate();
		return level;
	}
	
}
