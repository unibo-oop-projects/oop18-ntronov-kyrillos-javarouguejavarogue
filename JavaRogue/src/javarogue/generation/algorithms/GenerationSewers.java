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
		// Add missing walls
		this.wallUp();
		// Make doors
		this.makeDoors();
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
		// Boolean flag for rejected generation (not all rooms are connected)
		boolean accepted = true;
		// Connect rooms
		do {
			// Make corridors
			this.makeCorridors();
			// check if every room is connected
			accepted = this.checkRoomConnection();
		} while(!accepted);
	}
	
	// Returns true if all rooms are connected, false otherwise
	private boolean checkRoomConnection() {
		// Add a point in all rooms to a list
		List<Position> markers = new LinkedList<>();
		for(Room r : this.rooms) {
			markers.add(r.getFloor().get(new Random().nextInt(r.getFloor().size())));
		}
		// TODO BFS between all the points
		return true;
	}
	
	private void makeCorridors() {
		for(int i = 0; i < this.rooms.size(); i = i + 2) {
			Position start = this.getRandomPoint(this.rooms.get(i));
			Position finish = this.getRandomPoint(this.rooms.get((i + 1) % this.rooms.size()));
			Corridor corridor = new CorridorSimple(start, finish, this.dungeon);
			corridor.generate();
		}
	}
	
	private Position getRandomPoint(Room room) {
		// Simply select a random floor tile
		return room.getFloor().get(new Random().nextInt(room.getFloor().size()));
	}
	
	private void wallUp() {
		// Iterate over matrix
		for(int i = 0; i < this.dungeon.getRows(); i++) {
			for(int j = 0; j < this.dungeon.getCols(); j++) {
				// If a tile is FLOOR
				if(this.dungeon.get(i, j).equals(Tile.FLOOR_GREY)) {
					// Check its neighbors
					for(Position pos : this.getNeighbors(new Position(i, j))) {
						// If a neighbor is VOID, set it to BLOCK
						if(this.dungeon.get(pos.getX(), pos.getY()).equals(Tile.VOID)) {
							this.dungeon.set(pos.getX(), pos.getY(), Tile.BLOCK_GREY);
						}
					}
				}
			}
		}
	}
	
	private List<Position> getNeighbors(Position pos){
		int i = pos.getX();
		int j = pos.getY();
		List<Position> neighbors = new LinkedList<>();
		//Check all the 8 neighbors:
		//Up
		if(i - 1 >= 0) {
			neighbors.add(new Position(i - 1, j));
		}
		//Down
		if (i + 1 < this.dungeon.getRows()) {
			neighbors.add(new Position(i + 1, j));
		}
		// Left
		if (j - 1 >= 0) {
			neighbors.add(new Position(i, j - 1));
		}
		// Right
		if (j + 1 < this.dungeon.getCols()) {
			neighbors.add(new Position(i, j + 1));
		}
		// Up - Left
		if(i - 1 >= 0 && j - 1 >= 0) {
			neighbors.add(new Position(i - 1, j - 1));
		}
		// Up - Right
		if(i - 1 >= 0 && j + 1 < this.dungeon.getCols()) {
			neighbors.add(new Position(i - 1, j + 1));
		}
		// Down - Left
		if(i + 1 < this.dungeon.getRows() && j - 1 >= 0) {
			neighbors.add(new Position(i + 1, j - 1));
		}
		// Down - Right
		if(i + 1 < this.dungeon.getRows() && j + 1 < this.dungeon.getCols()) {
			neighbors.add(new Position(i + 1, j + 1));
		}
		return neighbors;
	}

	private void makeDoors() {
		// Search for gaps between two walls and put a door there
		for (int i = 0; i < this.dungeon.getRows(); i++) {
			for (int j = 0; j < this.dungeon.getCols(); j++) {
				// If a tile is a floor, check if N + S or W + E is a door
				if (this.dungeon.get(i, j).equals(Tile.FLOOR_GREY)) {
					if (i - 1 >= 0 && i + 1 < this.dungeon.getRows()) {
						if (!this.dungeon.get(i - 1, j).equals(Tile.BLOCK_GREY)
								&& !this.dungeon.get(i + 1, j).equals(Tile.BLOCK_GREY)
								&& !this.dungeon.get(i - 1, j).equals(Tile.FLOOR_GREY)
								&& !this.dungeon.get(i + 1, j).equals(Tile.FLOOR_GREY)) {
							this.dungeon.set(i, j, Tile.DEBUG);
						}
					}
					if (j - 1 >= 0 && j + 1 < this.dungeon.getCols()) {
						if (!this.dungeon.get(i, j - 1).equals(Tile.BLOCK_GREY)
								&& !this.dungeon.get(i, j + 1).equals(Tile.BLOCK_GREY)
								&& !this.dungeon.get(i, j - 1).equals(Tile.FLOOR_GREY)
								&& !this.dungeon.get(i, j + 1).equals(Tile.FLOOR_GREY)) {
							this.dungeon.set(i, j, Tile.DEBUG);
						}
					}
				}
			}
		}
	}
}
