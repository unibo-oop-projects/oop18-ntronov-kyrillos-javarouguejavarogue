package javarogue.generation.algorithms;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import javarogue.config.ConfigGame;
import javarogue.generation.corridor.Corridor;
import javarogue.generation.corridor.CorridorSimple;
import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.simplerooms.SimpleRoom;
import javarogue.generation.rooms.simplerooms.SimpleRoomEmpty;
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
		this.generateRooms(10);
		// Connect all the rooms with corridors
		this.connectRooms();
		// Finally, return.
		return dungeon;
	}

	private void generateRooms(int num) {
		Position randomOrigin;
		while(rooms.size() < num) {
			randomOrigin = new Position(new Random().nextInt(ConfigGame.levelSize), new Random().nextInt(ConfigGame.levelSize));
			Room room = new SimpleRoomEmpty(new SimpleRoom(randomOrigin));
			room.setReferenceTileMap(this.dungeon);
			if(room.canBeGenerated()) {
				room.generate();
				this.draw(room.getTileCoordinates());
				this.rooms.add(room);
			}
		}
	}
	
	private void draw(Map<Position, Tile> tiles) {
		for(Entry<Position, Tile> entry : tiles.entrySet()) {
			this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), entry.getValue());
		}
	}
	
	private void connectRooms() {
		//Connect each adjacent elements of rooms list
		for(int i = 0; i < this.rooms.size() - 1; i++) {
			this.makeCorridor(this.rooms.get(i), this.rooms.get(i + 1));
		}
	}
	
	private void makeCorridor(Room origin, Room destination) {
		Corridor corridor = new CorridorSimple();
	}
	

}
