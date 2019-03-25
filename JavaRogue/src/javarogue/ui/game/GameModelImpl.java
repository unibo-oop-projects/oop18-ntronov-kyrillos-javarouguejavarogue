package javarogue.ui.game;

import java.util.Optional;

import javarogue.config.ConfigGraphics;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.level.Level;
import javarogue.tileengine.TileSet;

public class GameModelImpl implements GameModel {

	private Optional<Level> level = Optional.empty();
	
	@Override
	public void generateLevel(int level) {
		// TODO implement level system
		this.level = Optional.of(new Level(new GenerationSewers(), new TileSet(ConfigGraphics.tilesetPath), 40, 40, 10));
		this.level.get().generate();
	}

	@Override
	public Optional<Level> getLevel() {
		return this.level;
	}

}
