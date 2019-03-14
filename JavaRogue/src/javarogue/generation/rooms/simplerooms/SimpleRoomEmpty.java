package javarogue.generation.rooms.simplerooms;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javarogue.generation.rooms.Room;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class SimpleRoomEmpty implements Room {

	private SimpleRoom room;
	private List<Position> doors = new ArrayList<>();
	
	public SimpleRoomEmpty(SimpleRoom room) {
		this.room = room;
	}
	
	@Override
	public boolean canBeGenerated() {
		return this.room.canBeGenerated();
	}
	
	@Override
	public void generate() {
		this.room.generate();
		//Decorates to builds doors
		this.makeDoors();
	}

	@Override
	public Map<Position, Tile> getTileCoordinates() {
		return this.room.getTileCoordinates();
	}

	@Override
	public Map<Position, Tile> getObjectCoordinates() {
		return this.room.getObjectCoordinates();
	}

	@Override
	public void setReferenceTileMap(Matrix<Tile> map) {
		this.room.setReferenceTileMap(map);
	}

	@Override
	public void setOrigin(Position origin) {
		this.room.setOrigin(origin);
	}
	
	@Override
	public List<Position> getDoors(){
		return this.doors;
	}
	
	private void makeDoors() {
		// Make 1 - 4 doors
		int doorNum = 1 + new Random().nextInt(4);
		for (int i = 0; i < doorNum; i++) {
			this.putDoor();
		}
		// Safe catch
		while(this.doors.isEmpty()) {
			this.putDoor();
		}
	}

	private void putDoor() {
		// Select random side
		int side = new Random().nextInt(4);
		switch (side) {
		// N
		case 1:
			Position doorN = this.selectRandomTile(Tile.WALL_GREY_N);
			this.room.getTileCoordinates().put(doorN, Tile.DOOR);
			this.doors.add(doorN);
			break;
		// S
		case 2:
			Position doorS = this.selectRandomTile(Tile.WALL_GREY_S);
			this.room.getTileCoordinates().put(doorS, Tile.DOOR);
			this.doors.add(doorS);
			break;
		// W
		case 3:
			Position doorW = this.selectRandomTile(Tile.WALL_GREY_W);
			this.room.getTileCoordinates().put(doorW, Tile.DOOR);
			this.doors.add(doorW);
			break;
		// E
		case 4:
			Position doorE = this.selectRandomTile(Tile.WALL_GREY_E);
			this.room.getTileCoordinates().put(doorE, Tile.DOOR);
			this.doors.add(doorE);
			break;
		}
	}

	private Position selectRandomTile(Tile type) {
		// Set to list
		List<Position> positions = new ArrayList<>();
		for (Position p : this.room.getTileCoordinates().keySet()) {
			positions.add(p);
		}
		// Try random position
		Tile selected = null;
		Position position = null;
		while(selected != type) {
			position = positions.get(new Random().nextInt(positions.size()));
			selected = this.room.getTileCoordinates().get(position);
		}
		return position;
	}

}
