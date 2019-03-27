package javarogue.ui.game;

import java.util.Optional;

import javarogue.config.ConfigGraphics;
import javarogue.generation.algorithms.GenerationSewers;
import javarogue.generation.algorithms.GenerationSewersBoss;
import javarogue.level.Level;
import javarogue.tileengine.TileSet;

public class GameModelImpl implements GameModel {

	private Optional<Level> level = Optional.empty();
	
	@Override
	public void generateLevel(int level) {
		this.level = Optional.of(this.makeLevelParameters(level));
		this.level.get().generate();
	}

	@Override
	public Optional<Level> getLevel() {
		return this.level;
	}
	
	private Level makeLevelParameters(int level) {
		// TODO Expand level system
		Level newLevel;
		switch(level) {
		case 0: newLevel = new Level(new GenerationSewers(30, 30, 8), new TileSet(ConfigGraphics.tilesetPath));
			break;
		case 1: newLevel = new Level(new GenerationSewers(40, 40, 10), new TileSet(ConfigGraphics.tilesetPath));
			break;
		case 2: newLevel = new Level(new GenerationSewers(50, 50, 14), new TileSet(ConfigGraphics.tilesetPath));
			break;
		case 3: newLevel = new Level(new GenerationSewersBoss(), new TileSet(ConfigGraphics.tilesetPath));
		default: newLevel = null;		
		}
		return newLevel;
	}

}
