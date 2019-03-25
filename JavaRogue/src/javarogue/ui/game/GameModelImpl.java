package javarogue.ui.game;

import java.util.Optional;

import javarogue.level.Level;

public class GameModelImpl implements GameModel {

	private Optional<Level> level = Optional.empty();
	
	@Override
	public void generateLevel(int level) {
		// TODO implement level system
		this.level = Optional.of(new Level(null, null, 40, 40, 10));
		this.level.get().generate();
	}

	@Override
	public Optional<Level> getLevel() {
		return this.level;
	}

}
