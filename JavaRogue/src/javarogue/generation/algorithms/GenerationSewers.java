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
import javarogue.generation.rooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class GenerationSewers implements GenerationAlgorithm {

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
		// Clean up and add missing walls
		this.cleanUp();
		// Finally, return.
		return dungeon;
	}

	// TODO implement a failsafe
	private void generateRooms(int num) {
		Position randomOrigin;
		// While generated rooms are less than num
		while(rooms.size() < num) {
			// Select a random point within game boundries
			randomOrigin = new Position(new Random().nextInt(ConfigGame.levelSize), new Random().nextInt(ConfigGame.levelSize));
			// Init a room
			Room room = new SimpleRoom(randomOrigin);
			room.setReferenceTileMap(this.dungeon);
			// Try to make a room
			if(room.canBeGenerated()) {
				room.generate();
				this.draw(room.getTileCoordinates());
				this.rooms.add(room);
			}
		}
	}
	
	private void draw(Map<Position, Tile> tiles) {
		// Simply iterate the map and copy tiles on the matrix accordingly
		for(Entry<Position, Tile> entry : tiles.entrySet()) {
			this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), entry.getValue());
		}
	}
	
	private void connectRooms() {
		// Connect rooms
		for(int i = 0; i < this.rooms.size(); i = i + 2) {
			Position start = this.getRandomPoint(this.rooms.get(i));
			Position finish = this.getRandomPoint(this.rooms.get((i + 1) % this.rooms.size()));
			/*DBG
			this.dungeon.set(start.getX(), start.getY(), Tile.DEBUG);
			this.dungeon.set(finish.getX(), finish.getY(), Tile.DEBUG);
			*/
			Corridor corridor = new CorridorSimple(start, finish, this.dungeon);
			corridor.generate();
		}
	}
	
	private Position getRandomPoint(Room room) {
		// Simply select a random floor tile
		return room.getFloor().get(new Random().nextInt(room.getFloor().size()));
	}
	
	private void cleanUp() {
		for(int i = 0; i < this.dungeon.getRows(); i++) {
			for(int j = 0; j < this.dungeon.getCols(); j++) {
				if(this.dungeon.get(i, j).equals(Tile.FLOOR_GREY)) {
					
				}
			}
		}
	}
	
}
