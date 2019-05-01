package javarogue.ui.game;

import java.util.Optional;

import javarogue.generation.LevelFactory;
import javarogue.generation.LevelFactoryImpl;
import javarogue.level.Level;

public class GameModelImpl implements GameModel {

	private Optional<Level> level = Optional.empty();
	private LevelFactory levelFactory;
	
	public GameModelImpl() {
		// TMP SEED
		long seed = 121233213;
		this.levelFactory = new LevelFactoryImpl(seed);
	}
	
	@Override
	public void generateLevel(int level) {
		this.level = Optional.of(this.levelFactory.generate(level));
		this.level.get().generate();
	}

	@Override
	public Optional<Level> getLevel() {
		return this.level;
	}
	
}
