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
	private final int MIN_ROOMS = 10;

	@Override
	public Matrix<Tile> generate() {
		// Create the level.
		dungeon = new Matrix<Tile>(ConfigGame.levelSize, ConfigGame.levelSize);
		// Prepare for generation
		dungeon.fill(Tile.VOID);
		// Add terrain features
		this.makeFeatures();
		// Make some simple rooms TODO figure out how many rooms to put
		this.generateRooms(this.MIN_ROOMS + new Random().nextInt(3));
		// Connect all the rooms with corridors
		this.connectRooms();
		// Add missing walls
		this.wallUp();
		// Make doors
		this.makeDoors();
		// Place stairs
		this.makeStairs();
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
			Room room = this.randomSewerRoom(randomOrigin);
			room.setReferenceTileMap(this.dungeon);
			// Try to make a room
			if(room.canBeGenerated()) {
				room.generate();
				this.draw(room.getTileCoordinates());
				this.rooms.add(room);
			}
		}
	}
	
	private Room randomSewerRoom(Position origin) {
		// Selects a room type
		// 100% room
		//int roll = 1 + new Random().nextInt(100);
		return new SimpleRoom(origin);
	}
	
	private void draw(Map<Position, Tile> tiles) {
		// Simply iterate the map and copy tiles on the matrix accordingly
		for(Entry<Position, Tile> entry : tiles.entrySet()) {
			this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), entry.getValue());
		}
	}

	private void connectRooms() {
		// Make a corridor between every room pair
		for(int i = 0; i < this.rooms.size(); i++) {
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
				// If a tile is FLOOR or WATER
				if(this.dungeon.get(i, j).equals(Tile.FLOOR) || this.dungeon.get(i, j).equals(Tile.WATER)) {
					// Check its neighbors
					for(Position pos : this.getNeighbors(new Position(i, j))) {
						// If a neighbor is VOID, set it to BLOCK
						if(this.dungeon.get(pos.getX(), pos.getY()).equals(Tile.VOID)) {
							this.dungeon.set(pos.getX(), pos.getY(), Tile.BLOCK);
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
		if (i + 1 < this.dungeon.getRows() && j + 1 < this.dungeon.getCols()) {
			neighbors.add(new Position(i + 1, j + 1));
		}
		return neighbors;
	}

	private void makeDoors() {
		// Search for gaps between two walls and put a door there
		for (int i = 0; i < this.dungeon.getRows(); i++) {
			for (int j = 0; j < this.dungeon.getCols(); j++) {
				// If a tile is a floor, check if N + S or W + E is a door
				if (this.dungeon.get(i, j).equals(Tile.FLOOR)) {
					boolean adjDoor = false;
					for (Position p : this.getNeighbors(new Position(i, j))) {
						if (this.dungeon.get(p.getX(), p.getY()).equals(Tile.DOOR_HORZ)
								|| this.dungeon.get(p.getX(), p.getY()).equals(Tile.DOOR_HORZ)) {
							adjDoor = true;
						}
					}
					if (!adjDoor) {
						if (i - 1 >= 0 && i + 1 < this.dungeon.getRows()) {
							if (!this.dungeon.get(i - 1, j).equals(Tile.BLOCK)
									&& !this.dungeon.get(i + 1, j).equals(Tile.BLOCK)
									&& !this.dungeon.get(i - 1, j).equals(Tile.FLOOR)
									&& !this.dungeon.get(i + 1, j).equals(Tile.FLOOR)
									&& !this.dungeon.get(i - 1, j).equals(Tile.WATER)
									&& !this.dungeon.get(i + 1, j).equals(Tile.WATER)) {
								this.dungeon.set(i, j, Tile.DOOR_VERT);
							}
						}
						if (j - 1 >= 0 && j + 1 < this.dungeon.getCols()) {
							if (!this.dungeon.get(i, j - 1).equals(Tile.BLOCK)
									&& !this.dungeon.get(i, j + 1).equals(Tile.BLOCK)
									&& !this.dungeon.get(i, j - 1).equals(Tile.FLOOR)
									&& !this.dungeon.get(i, j + 1).equals(Tile.FLOOR)
									&& !this.dungeon.get(i, j - 1).equals(Tile.WATER)
									&& !this.dungeon.get(i, j + 1).equals(Tile.WATER)) {
								this.dungeon.set(i, j, Tile.DOOR_HORZ);
							}
						}
					}
				}
			}
		}
	}

	private void makeFeatures() {
		// Roll for feature, 50% nothing, 50% pool, 25% canal
		int roll = new Random().nextInt(100);
		if (roll < 25) {
			this.makeCanals();
		} else if(roll < 50){
			this.makePool();
		}
	}

	private void makeCanals() {
		// Roll for number of canals 1 - 2
		int roll = 1 + new Random().nextInt(2);
		for (int k = 0; k < roll; k++) {
			// Roll for vertical / horizontal
			roll = new Random().nextInt(2);
			// Select an origin

			if (roll == 0) {
				// Roll for size 4 -6
				roll = 2 + new Random().nextInt(2);
				// Vertical, top row
				Position origin = new Position(0,
						this.dungeon.getRows() / 4 + new Random().nextInt(this.dungeon.getRows() / 4));
				// Draw
				for (int i = 0; i < this.dungeon.getRows(); i++) {
					for (int j = 0; j < roll; j++) {
						this.dungeon.set(origin.getX() + i, origin.getY() + j, Tile.WATER);
					}
				}
			} else {
				// Roll for size 2 - 4
				roll = 2 + new Random().nextInt(2);
				// Horizontal left row
				Position origin = new Position(
						this.dungeon.getCols() / 4 + new Random().nextInt(this.dungeon.getCols() / 4), 0);
				// Draw
				for (int i = 0; i < roll; i++) {
					for (int j = 0; j < this.dungeon.getCols(); j++) {
						this.dungeon.set(origin.getX() + i, origin.getY() + j, Tile.WATER);
					}
				}
			}
		}
	}

	private void makePool() {
		// Select random origin (within the middle quadrant) and size
		Position origin = new Position(this.dungeon.getRows() / 4 + new Random().nextInt(this.dungeon.getRows() / 4),
				this.dungeon.getCols() / 4 + new Random().nextInt(this.dungeon.getCols() / 4));
		int rows = new Random().nextInt(this.dungeon.getRows() / 2);
		int cols = new Random().nextInt(this.dungeon.getCols() / 2);
		// Draw in bound parts
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (origin.getY() + j < this.dungeon.getCols() && origin.getX() + i < this.dungeon.getRows()) {
					if (this.dungeon.get(origin.getX() + i, origin.getY() + j).equals(Tile.VOID)
							|| this.dungeon.get(origin.getX() + i, origin.getY() + j).equals(Tile.FLOOR)) {
						this.dungeon.set(origin.getX() + i, origin.getY() + j, Tile.WATER);
					}
				}
			}
		}
	}
	
	private void makeStairs() {
		// Simply, find two room points and place stairs
		Room randomA = this.rooms.get(new Random().nextInt(this.rooms.size()));
		Room randomB = this.rooms.get(new Random().nextInt(this.rooms.size()));
		// Make sure they are not the same room
		while(randomA.equals(randomB)) {
			randomB = this.rooms.get(new Random().nextInt(this.rooms.size()));
		}
		// Find positions
		Position entrance = randomA.getFloor().get(new Random().nextInt(randomA.getFloor().size()));
		Position exit = randomB.getFloor().get(new Random().nextInt(randomB.getFloor().size()));
		// Draw
		this.dungeon.set(entrance.getX(), entrance.getY(), Tile.STAIRS_UP);
		this.dungeon.set(exit.getX(), exit.getY(), Tile.STAIRS_DOWN);
		
	}
}
