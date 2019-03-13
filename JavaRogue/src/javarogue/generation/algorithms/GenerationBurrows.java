package javarogue.generation.algorithms;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import javarogue.config.ConfigGame;
import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.simplerooms.FeaturesAlgorithm;
import javarogue.generation.rooms.simplerooms.FeaturesAlgorithmBridge;
import javarogue.generation.rooms.simplerooms.FeaturesAlgorithmColumns;
import javarogue.generation.rooms.simplerooms.FeaturesAlgorithmVault;
import javarogue.generation.rooms.simplerooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class GenerationBurrows implements GenerationAlgorithm {

	private Matrix<Tile> dungeon;
	private List<Room> rooms = new LinkedList<>();

	@Override
	public Matrix<Tile> generate() {
		// Create the level.
		dungeon = new Matrix<Tile>(ConfigGame.levelSize, ConfigGame.levelSize);
		// Prepare for generation
		dungeon.fill(Tile.VOID);
		// Make some simple rooms TODO figure out how many rooms to put
		Position randomOrigin;
		FeaturesAlgorithm features;
		while(rooms.size() < 10) {
			randomOrigin = new Position(new Random().nextInt(ConfigGame.levelSize), new Random().nextInt(ConfigGame.levelSize));
			features = this.randomFeatures();
			Room room = new SimpleRoom(randomOrigin, features);
			room.setReferenceTileMap(this.dungeon);
			if(room.canBeGenerated()) {
				room.generate();
				this.draw(room.getTileCoordinates());
				this.rooms.add(room);
			}
		}
		// Connect all the rooms with corridors
		
		// Add Room features according to room algorithms
		
		// Finally, return.
		return dungeon;
	}
	
	private void draw(Map<Position, Tile> tiles) {
		for(Entry<Position, Tile> entry : tiles.entrySet()) {
			this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), entry.getValue());
		}
	}
	
	private FeaturesAlgorithm randomFeatures() {
		// Roll 1 -100
		int i = 1 + new Random().nextInt(100);
		// 40% empty
		if(i <= 40) {
			return null;
		}
		// 30% columns
		if(i <= 60) {
			return new FeaturesAlgorithmColumns();
		}
		// 20% bridge
		if(i <= 80) {
			return new FeaturesAlgorithmBridge();
		}
		// 10% vault
		if(i <= 100) {
			return new FeaturesAlgorithmVault();
		}
		// unreachable default
		return null;
	}

}
