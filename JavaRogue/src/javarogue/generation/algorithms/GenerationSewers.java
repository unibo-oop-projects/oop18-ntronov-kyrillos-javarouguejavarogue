package javarogue.generation.algorithms;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import javarogue.generation.corridor.Corridor;
import javarogue.generation.corridor.CorridorImpl;
import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.SimpleRoom;
import javarogue.generation.rooms.sewers.SimpleRoomAngelFountain;
import javarogue.generation.rooms.sewers.SimpleRoomCages;
import javarogue.generation.rooms.sewers.SimpleRoomRatNest;
import javarogue.generation.rooms.sewers.SimpleRoomSlime;
import javarogue.generation.rooms.sewers.SimpleRoomThievesDen;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class GenerationSewers implements GenerationAlgorithm {

	private Matrix<Tile> dungeon;
	private Matrix<Tile> objects;
	private List<Room> rooms;
	private int roomNumber;
	private int width;
	private int height;
	
	private boolean hasThievesDen = false;
	private boolean hasAngelFountain = false;
	private int ratNestCount = 0;
	private int slimeRoomCount = 0;
	
	public GenerationSewers(int width, int height, int roomNumber) {
		this.rooms = new LinkedList<>();
		this.width = width;
		this.height = height;
		this.roomNumber = roomNumber;
	}

	@Override
	public Matrix<Tile> generateTiles() {
		// Create the level.
		dungeon = new Matrix<Tile>(this.height, this.width);
		// Prepare for generation
		dungeon.fill(Tile.VOID);
		// Add terrain features
		this.makeFeatures();
		// Make some simple rooms
		this.generateRooms(this.roomNumber + new Random().nextInt(3));
		// Connect all the rooms with corridors
		this.connectRooms();
		// Add missing walls
		this.makeWalls();
		// Repalce some tiles for random alts
		this.makeAltTiles();
		// Finally, return.
		return dungeon;
	}
	
	@Override
	public Matrix<Tile> generateObjects(){
		// Create the objects layer
		objects = new Matrix<Tile>(this.height, this.width);
		// Prepare for overlaying
		objects.fill(Tile.ALPHA);
		// Make doors
		this.makeDoors();
		// Place Traps
		this.makeTraps();
		// Place loot
		this.makeLoot();
		// Generate room objects
		this.makeObjects();
		// Replace some objects for random objects
		this.makeAltObjects();
		// Place stairs
		this.makeStairs();
		// Place monsters
		this.makeMonsters();
		return this.objects;
	}

	private void generateRooms(int num) {
		int failsafe = 0;
		Position randomOrigin;
		// While generated rooms are less than num
		while(rooms.size() < num) {
			// Select a random point within game boundries
			randomOrigin = new Position(new Random().nextInt(this.height), new Random().nextInt(this.width));
			// Init a room
			Room room = this.randomSewerRoom(randomOrigin);
			// Try to make a room
			if(room.canBeGenerated()) {
				room.generate();
				this.draw(room.getTileCoordinates());
				this.rooms.add(room);
			}
			// Catch impossible generations
			failsafe++;
			if(failsafe > 1000) {
				this.dungeon.fill(Tile.VOID);
				this.rooms.clear();
				failsafe = 0;
			}
		}
	}
	
	private Room randomSewerRoom(Position origin) {
		// Selects a room type
		// 50% empty room
		// 10% RatNest
		// 5% ThievesDen
		// 10% SlimeRoom
		// 5% Angel fountain
		// 10% Cages
		int roll = new Random().nextInt(99);
		SimpleRoom room = new SimpleRoom(origin, this.dungeon);
		if(roll < 50) {
			return room;
		} else if(roll < 60) {
			if(this.ratNestCount < 2) {
				this.ratNestCount++;
				return new SimpleRoomRatNest(room);				
			} else {
				return room;
			}			
		} else if(roll < 65) {
			if(!this.hasThievesDen) {
				this.hasThievesDen = true;
				return new SimpleRoomThievesDen(room);				
			} else {
				return room;
			}			
		} else if(roll < 75) {
			if(this.slimeRoomCount < 2) {
				this.slimeRoomCount++;
				return new SimpleRoomSlime(room);				
			} else {
				return room;
			}	
		} else if(roll < 85) {
			if(!this.hasAngelFountain) {
				this.hasAngelFountain = true;
				return new SimpleRoomAngelFountain(room);
			} else {
				return room;
			}
		} else if (roll < 90) {
			return new SimpleRoomCages(room);
		} else {
			return room;
		}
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
			Corridor corridor = new CorridorImpl(start, finish, this.dungeon);
			corridor.generate();
		}
	}
	
	private Position getRandomPoint(Room room) {
		// Simply select a random floor tile
		return room.getFloor().get(new Random().nextInt(room.getFloor().size()));
	}
	
	private void makeWalls() {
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
								this.objects.set(i, j, Tile.DOOR_VERT);
							}
						}
						if (j - 1 >= 0 && j + 1 < this.dungeon.getCols()) {
							if (!this.dungeon.get(i, j - 1).equals(Tile.BLOCK)
									&& !this.dungeon.get(i, j + 1).equals(Tile.BLOCK)
									&& !this.dungeon.get(i, j - 1).equals(Tile.FLOOR)
									&& !this.dungeon.get(i, j + 1).equals(Tile.FLOOR)
									&& !this.dungeon.get(i, j - 1).equals(Tile.WATER)
									&& !this.dungeon.get(i, j + 1).equals(Tile.WATER)) {
								this.objects.set(i, j, Tile.DOOR_HORZ);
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

	private void makeAltTiles() {
		// Random tile replacement
		// Roll for whole floor
		int floorRoll = new Random().nextInt(100);
		Tile floor = Tile.FLOOR;
		if(floorRoll < 20) {
			floor = Tile.FLOOR_ALT_1;
		} else if(floorRoll < 25) {
			floor = Tile.FLOOR_ALT_2;
		}
		for (int i = 0; i < this.dungeon.getRows(); i++) {
			for (int j = 0; j < this.dungeon.getCols(); j++) {
				Tile t = this.dungeon.get(i, j);
				if (t == Tile.BLOCK) {
					// Blocks
					int roll = new Random().nextInt(100);
					if (roll < 15) {
						this.dungeon.set(i, j, Tile.BLOCK_ALT);
					}
				} else if (t == Tile.WATER) {
					// Water
					int roll = new Random().nextInt(100);
					if (roll < 1) {
						this.dungeon.set(i, j, Tile.WATER_ALT_1);
					} else if (roll < 4) {
						this.dungeon.set(i, j, Tile.WATER_ALT_2);
					} else if (roll < 10) {
						this.dungeon.set(i, j, Tile.WATER_ALT_3);
					}
				} else if ( floor != Tile.FLOOR && t == Tile.FLOOR) {
					this.dungeon.set(i, j, floor);
				}
			}
		}
	}

	private void makeStairs() {
		// Simply, find two room points and place stairs
		Room randomA = this.rooms.get(new Random().nextInt(this.rooms.size()));
		Room randomB = this.rooms.get(new Random().nextInt(this.rooms.size()));
		// Make sure they are not the same room and start room is empty
		while(randomA.getObjectCoordinates() != null) {
			randomA = this.rooms.get(new Random().nextInt(this.rooms.size()));
		}
		while(randomA.equals(randomB)) {
			randomB = this.rooms.get(new Random().nextInt(this.rooms.size()));
		}
		// Find positions
		Position entrance = randomA.getFloor().get(new Random().nextInt(randomA.getFloor().size()));
		Position exit = randomB.getFloor().get(new Random().nextInt(randomB.getFloor().size()));
		// Draw
		this.objects.set(entrance.getX(), entrance.getY(), Tile.STAIRS_UP);
		this.objects.set(exit.getX(), exit.getY(), Tile.STAIRS_DOWN);
		
	}
	
	private void makeObjects() {
		for(Room r : this.rooms) {
			//TODO super weird bug, if I change != null to is empty or optional everything breaks.
			if(r.getObjectCoordinates() != null) {
				// Special rooms
				for(Entry<Position, Tile> e : r.getObjectCoordinates().entrySet()) {
					this.objects.set(e.getKey().getX(), e.getKey().getY(), e.getValue());
				}
			} else {
				// Empty rooms
				Room randRoom = this.rooms.get(new Random().nextInt(this.rooms.size()));
				Position randPos = randRoom.getFloor().get(new Random().nextInt(randRoom.getFloor().size()));
				while(this.objects.get(randPos.getX(), randPos.getY()) != Tile.ALPHA) {
					randPos = randRoom.getFloor().get(new Random().nextInt(randRoom.getFloor().size()));
				}
				// Random:
				// Shrine	10%
				// Fountain	10%
				// Nothing 80%
				int roll = new Random().nextInt(100);
				if(roll < 10) {
					this.objects.set(randPos.getX(), randPos.getY(), Tile.SHRINE);
				} else if(roll < 20) {
					this.objects.set(randPos.getX(), randPos.getY(), Tile.FOUNTAIN);
				}		
			}
		}
	}

	private void makeTraps() {
		for (int i = 0; i < this.dungeon.getRows(); i++) {
			for (int j = 0; j < this.dungeon.getCols(); j++) {
				if (this.dungeon.get(i, j) == Tile.FLOOR || this.dungeon.get(i, j) == Tile.FLOOR_ALT_1
						|| this.dungeon.get(i, j) == Tile.FLOOR_ALT_2 && this.objects.get(i, j) == Tile.ALPHA) {
					int roll = new Random().nextInt(100);
					if (roll < 3) {
						this.objects.set(i, j, Tile.TRAP);
					}
				}
			}
		}
	}
	
	private void makeLoot() {
		// 3 to 5 loot
		for(int i = 0; i < 4 + new Random().nextInt(2); i++) {
			// Random room
			Room rand = this.rooms.get(new Random().nextInt(this.rooms.size()));
			// Random pos
			Position pos = this.getRandomPoint(rand);
			// Place it
			this.objects.set(pos.getX(), pos.getY() , Tile.CHEST);
		}
	}
	
	private void makeMonsters() {
		for (int i = 0; i < this.dungeon.getRows(); i++) {
			for (int j = 0; j < this.dungeon.getCols(); j++) {
				if (this.dungeon.get(i, j) == Tile.FLOOR || this.dungeon.get(i, j) == Tile.FLOOR_ALT_1
						|| this.dungeon.get(i, j) == Tile.FLOOR_ALT_2 && this.objects.get(i, j) == Tile.ALPHA) {
					int roll= new Random().nextInt(100);
					if(roll < 4) {
						roll = new Random().nextInt(99);
						// Roll for monster:
						// Slime		35%
						// Rat			35%
						// Thief		4%
						// Goblin		24%
						// Trash Golem	2%
						if (roll < 35) {
							// Slime
							this.objects.set(i, j, Tile.ENEMY_1);
						} else if (roll < 70) {
							// Rat
							this.objects.set(i, j, Tile.ENEMY_2);
						} else if (roll < 74) {
							// Thief
							this.objects.set(i, j, Tile.ENEMY_3);
						} else if (roll < 98) {
							// Goblin
							this.objects.set(i, j, Tile.ENEMY_4);
						} else {
							// Trash Golem
							this.objects.set(i, j, Tile.ENEMY_5);
						}
					}				
				}
			}
		}
	}

	private void makeAltObjects() {
		// Doors
		for (int i = 0; i < this.objects.getRows(); i++) {
			for (int j = 0; j < this.objects.getCols(); j++) {
				if(this.objects.get(i, j) == Tile.DOOR_HORZ) {
					int roll = new Random().nextInt(100);
					if(roll < 10) {
						this.objects.set(i, j, Tile.DOOR_HORZ_ALT);
					}
				} else if(this.objects.get(i, j) == Tile.DOOR_VERT) {
					int roll = new Random().nextInt(100);
					if(roll < 15) {
						this.objects.set(i, j, Tile.DOOR_VERT_ALT);
					}
				}
			}
		}
	}
}
