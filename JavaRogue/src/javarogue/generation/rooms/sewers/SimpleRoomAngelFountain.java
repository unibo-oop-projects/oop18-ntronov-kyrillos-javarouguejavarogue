package javarogue.generation.rooms.sewers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class SimpleRoomAngelFountain implements Room {
	
	private SimpleRoom base;
	private Map<Position, Tile> objects;
	
	public SimpleRoomAngelFountain(SimpleRoom base) {
		this.objects = new HashMap<>();
		this.base = base;
	}

	@Override
	public boolean canBeGenerated() {
		return this.base.canBeGenerated();
	}

	@Override
	public void generate() {
		this.base.generate();
		// add an angel fountain somewhere in the room
		Position random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
		while(this.getNeighbors(random).contains(Tile.WALL_N) ||
				this.getNeighbors(random).contains(Tile.WALL_S) ||
				this.getNeighbors(random).contains(Tile.WALL_E) ||
				this.getNeighbors(random).contains(Tile.WALL_W)) {
			random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
		}
		this.objects.put(random, Tile.OBJECT_XL_NW);
		this.objects.put(new Position(random.getX(), random.getY() + 1), Tile.OBJECT_XL_NE);
		this.objects.put(new Position(random.getX() + 1, random.getY()), Tile.OBJECT_XL_SW);
		this.objects.put(new Position(random.getX() + 1, random.getY() + 1), Tile.OBJECT_XL_SE);
	}

	@Override
	public void setReferenceTileMap(Matrix<Tile> map) {
		this.base.setReferenceTileMap(map);
	}

	@Override
	public void setOrigin(Position origin) {
		this.base.setOrigin(origin);
	}

	@Override
	public Map<Position, Tile> getTileCoordinates() {
		return this.base.getTileCoordinates();
	}

	@Override
	public Map<Position, Tile> getObjectCoordinates() {
		return this.objects;
	}

	@Override
	public List<Position> getFloor() {
		return this.base.getFloor();
	}
	
	private List<Tile> getNeighbors(Position pos) {
		List<Position> neighborsPos = new ArrayList<>();
		neighborsPos.add(new Position(pos.getX() + 1, pos.getY()));
		neighborsPos.add(new Position(pos.getX() - 1, pos.getY()));
		neighborsPos.add(new Position(pos.getX(), pos.getY() + 1));
		neighborsPos.add(new Position(pos.getX(), pos.getY() - 1));
		List<Tile> neighbors = new ArrayList<>();
		for(Position p : neighborsPos) {
			neighbors.add(this.getTileCoordinates().get(p));
		}
		return neighbors;
	}
	
}
