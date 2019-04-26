package javarogue.generation.algorithms;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import javarogue.generation.corridor.Corridor;
import javarogue.generation.corridor.CorridorImpl;
import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

/**
 * 
 * Simple generation algorithm, creates connected rooms and fill them with
 * objects according to rules:
 * 
 * 
 * 
 */
public class Generation implements GenerationAlgorithm {

	// -- Matrixes --
	private Matrix<Tile> dungeon;
	private Matrix<Tile> objects;
	// -- Data Structures --
	private List<Room> rooms;
	// -- Parameters --
	private int roomNumber;
	private int width;
	private int height;
	// -- Seeded random number generator --
	private Random random;
	/**
	 * 
	 * Generates a dungeon of provided width and height with provided number of rooms.
	 * 
	 * @param width			Dungeon width.
	 * @param height		Dungeon height.
	 * @param roomNumber	Number of rooms.
	 */
	public Generation(int width, int height, int roomNumber, long seed) {
		this.rooms = new LinkedList<>();
		this.width = width;
		this.height = height;
		this.roomNumber = roomNumber;
		this.random = new Random();
		this.random.setSeed(seed);
	}

	@Override
	public Matrix<Tile> generateTiles() {
		// Allocate resources
		this.dungeon = new Matrix<Tile>(this.height, this.width);
		// Prepare for generation
		this.dungeon.fill(Tile.VOID);
		// Make some simple rooms
		this.generateRooms(this.roomNumber);
		// Connect all the rooms with corridors
		this.connectRooms();
		// Add missing walls
		this.makeWalls();
		// Finally, return.
		return dungeon;
	}
	
	@Override
	public Matrix<Tile> generateObjects(){
		// Tiles must be generated
		if(this.dungeon == null) {
			throw new IllegalStateException("Cannot generate objects in an empty level");
		}
		// Create the objects layer
		this.objects = new Matrix<Tile>(this.height, this.width);
		// Prepare for overlaying
		this.objects.fill(Tile.ALPHA);
		// Make doors
		this.makeDoors();
		// Place Traps
		this.makeTraps();
		// Place loot
		this.makeLoot();
		// Place stairs
		this.makeStairs();
		// Place monsters
		this.makeMonsters();
		// Make special rooms
		this.makeSpecialRooms();
		return this.objects;
	}

	// -- Generate Rooms --
	
	private void generateRooms(int num) {
		// Fail safe for faulty or impossible generations.
		int failsafe = 0;
		// Random origin to generate a room.
		Position randomOrigin;
		// While generated rooms are less than target room number...
		while(rooms.size() < num) {
			// Select a random point within game boundaries.
			randomOrigin = new Position(1 + random.nextInt(this.height - 2), 1 + random.nextInt(this.width - 2));
			// Init a room
			Room room = new SimpleRoom(randomOrigin, this.dungeon, this.random);
			// Try to make a room
			if(room.canBeGenerated()) {
				room.generate();
				this.addTiles(room.getTileCoordinates());
				this.rooms.add(room);
			}
			// Catch impossible generations.
			failsafe++;
			if(failsafe > 1000) {
				// Hard reset.
				this.dungeon.fill(Tile.VOID);
				this.rooms.clear();
				failsafe = 0;
			}
		}
	}
		
	private void addTiles(Map<Position, Tile> tiles) {
		// Simply iterate the map and copy tiles on the matrix accordingly
		for(Entry<Position, Tile> entry : tiles.entrySet()) {
			this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), entry.getValue());
		}
	}

	// -- Connect Rooms --
	
	private void connectRooms() {
		// Make a corridor between every room pair
		for(int i = 0; i < this.rooms.size(); i++) {
			Position start = this.getRandomPoint(this.rooms.get(i));
			Position finish = this.getRandomPoint(this.rooms.get((i + 1) % this.rooms.size()));
			Corridor corridor = new CorridorImpl(start, finish, this.dungeon);
			corridor.generate();
		}
	}
	
	private Position getRandomPoint(Room room) {
		// Simply select a random floor tile
		return room.getFloor().get(random.nextInt(room.getFloor().size()));
	}

	// -- Objects --

	private void makeDoors() {
		// Prepare lists
		List<Tile> vertConnections = Arrays.asList(Tile.WALL_E, Tile.WALL_W);
		List<Tile> horzConnections = Arrays.asList(Tile.WALL_N, Tile.WALL_S);
		List<Tile> cornerConnections = Arrays.asList(Tile.CORNER_NE, Tile.CORNER_NW, Tile.CORNER_SE, Tile.CORNER_SW);
		// Scan level matrix for floor tiles adjacent to walls
		this.dungeon.doubleFor((i, j) -> {
			if (this.dungeon.get(i, j).equals(Tile.FLOOR)) {
				// Check N\S for verts
				if (i - 1 >= 0 && i + 1 < this.dungeon.getRows()) {
					if ((vertConnections.contains(this.dungeon.get(i - 1, j))
							|| cornerConnections.contains(this.dungeon.get(i - 1, j)))
							&& (vertConnections.contains(this.dungeon.get(i + 1, j))
									|| cornerConnections.contains(this.dungeon.get(i + 1, j)))) {
						// 10% locked
						int roll = this.random.nextInt(100);
						if(roll < 10) {
							this.objects.set(i, j, Tile.DOOR_VERT_LOCKED);
						} else {
							this.objects.set(i, j, Tile.DOOR_VERT);
						}						
					}
				}
				// Check W\E for horz
				if (j - 1 >= 0 && j + 1 < this.dungeon.getCols()) {
					if ((horzConnections.contains(this.dungeon.get(i, j - 1))
							|| cornerConnections.contains(this.dungeon.get(i, j - 1)))
							&& (horzConnections.contains(this.dungeon.get(i, j + 1))
									|| cornerConnections.contains(this.dungeon.get(i, j + 1)))) {
						// 10% locked
						int roll = this.random.nextInt(100);
						if(roll < 10) {
							this.objects.set(i, j, Tile.DOOR_HORZ_LOCKED);
						} else {
							this.objects.set(i, j, Tile.DOOR_HORZ);
						}
					}
				}
			}
		});
	}

	private void makeTraps() {
		// Calculate trap amount = 2% of rows x cols
		int trapNum = this.dungeon.getRows() * this.dungeon.getCols() * 2 / 100;
		this.seedObjects(Tile.TRAP, trapNum);
	}
	
	private void makeLoot() {
		// Calculate chest amount = 0.5% of rows x cols
		int chestNum = (int)(this.dungeon.getRows() * this.dungeon.getCols() * 0.5 / 100);
		// Calculate fountain amount = 0.5% of rows x cols
		int fountainNum = (int)(this.dungeon.getRows() * this.dungeon.getCols() * 0.25 / 100);
		// Calculate shrine amount = 0.5% of rows x cols
		int shrineNum = (int)(this.dungeon.getRows() * this.dungeon.getCols() * 0.175 / 100);
		// Place objects
		this.seedObjectsInRooms(Tile.CHEST, chestNum);
		this.seedObjectsInRooms(Tile.FOUNTAIN, fountainNum);
		this.seedObjectsInRooms(Tile.SHRINE, shrineNum);
	}
	
	private void makeStairs() {
		this.seedObjectsInRooms(Tile.STAIRS_DOWN, 1);
		this.seedObjectsInRooms(Tile.STAIRS_UP, 1);
	}
	
	private void makeMonsters() {
		// Randomize monster quantity.
		// Initial Monster quantity = 2.4% of row x col
		int monNum = (int)(this.dungeon.getRows() * this.dungeon.getCols() * 2 / 100);
		// Vary it by 25 %
		int var = -25 + this.random.nextInt(51);
		monNum += monNum * var / 100;
		// Divide into types:
		// Slime	35%
		// Rat		30%
		// Thief	15%
		// Goblin	15%
		// Golem	5%
		int slimeNum = (int)(monNum * 35 / 100);
		int ratNum = (int)(monNum * 30 / 100);
		int thiefNum = (int)(monNum * 15 / 100);
		int goblinNum = (int)(monNum * 15 / 100);
		int golemNum = (int)(monNum * 5 / 100);
		// Seed
		this.seedObjectsInRooms(Tile.SLIME, slimeNum);
		this.seedObjectsInRooms(Tile.RAT, ratNum);
		this.seedObjectsInRooms(Tile.THIEF, thiefNum);
		this.seedObjectsInRooms(Tile.GOBLIN, goblinNum);
		this.seedObjectsInRooms(Tile.GOLEM, golemNum);
	}

	private void seedObjects(Tile object, int num) {
		while (num > 0) {
			int row = this.random.nextInt(this.dungeon.getRows());
			int col = this.random.nextInt(this.dungeon.getCols());
			if (this.dungeon.get(row, col).equals(Tile.FLOOR) && this.objects.get(row, col).equals(Tile.ALPHA)) {
				this.objects.set(row, col, object);
				num--;
			}
		}
	}
	
	private void seedObjectsInRooms(Tile object, int num) {
		while (num > 0) {
			Room room = this.rooms.get(this.random.nextInt(this.rooms.size()));
			Position selection = room.getFloor().get(this.random.nextInt(room.getFloor().size()));
			int row = selection.getX();
			int col = selection.getY();
			if (this.dungeon.get(row, col).equals(Tile.FLOOR) && this.objects.get(row, col).equals(Tile.ALPHA)) {
				this.objects.set(row, col, object);
				num--;
			}
		}
	}
	
	// -- Special Rooms --
	
	private void makeSpecialRooms() {
		// "Decorate" rooms based on object quantity.
		this.makeVaults();
		this.makePools();
	}

	private void makeVaults() {
		// If a room has at least 3 chests it becomes a vault
		for (Room room : this.rooms) {
			int chestCount = 0;
			for (Position pos : room.getFloor()) {
				if (this.objects.get(pos.getX(), pos.getY()).equals(Tile.CHEST)) {
					chestCount++;
				}
			}
			if (chestCount >= 3) {
				for (Entry<Position, Tile> entry : room.getTileCoordinates().entrySet()) {
					if (entry.getValue().equals(Tile.FLOOR)) {
						this.dungeon.set(entry.getKey().getX(), entry.getKey().getY(), Tile.FLOOR_ALT_1);
						if(this.objects.get(entry.getKey().getX(), entry.getKey().getY()).equals(Tile.ALPHA)) {
							this.objects.set(entry.getKey().getX(), entry.getKey().getY(), Tile.TRAP);
						}
					}
				}
			}
		}
	}
	
	private void makePools() {
		for (Room room : this.rooms) {
			int objectCount = 0;
			for (Position pos : room.getFloor()) {
				if (!this.objects.get(pos.getX(), pos.getY()).equals(Tile.ALPHA)) {
					objectCount++;
				}
			}
			if(objectCount < 3) {
				for(Position pos : room.getFloor()) {
					if(this.objects.get(pos.getX(), pos.getY()).equals(Tile.ALPHA)) {
						this.dungeon.set(pos.getX(), pos.getY(), Tile.WATER);
					}				
				}
			}
		}
	}

	// -- Clean up --

	private void makeWalls() {
		// Iterate over matrix
		this.dungeon.doubleFor((i, j) -> {
			// If a tile is FLOOR or WATER
			if (this.dungeon.get(i, j).equals(Tile.FLOOR) || this.dungeon.get(i, j).equals(Tile.WATER)) {
				// Check its neighbors
				for (Position pos : this.getNeighbors(new Position(i, j))) {
					// If a neighbor is VOID, set it to BLOCK
					if (this.dungeon.get(pos.getX(), pos.getY()).equals(Tile.VOID)) {
						this.dungeon.set(pos.getX(), pos.getY(), Tile.BLOCK);
					}
				}
			}
		});
	}

	private List<Position> getNeighbors(Position pos) {
		List<Position> neighbors = new LinkedList<>();
		//Check Moor neighbors:
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				// Handle bounds
				if (pos.getX() - 1 + i >= 0 && pos.getY() - 1 + j >= 0 && pos.getX() - 1 + i < this.dungeon.getRows()
						&& pos.getY() - 1 + j < this.dungeon.getCols()) {
					neighbors.add(new Position(pos.getX() - 1 + i, pos.getY() - 1 + j));
				}
			}
		}
		return neighbors;
	}

}