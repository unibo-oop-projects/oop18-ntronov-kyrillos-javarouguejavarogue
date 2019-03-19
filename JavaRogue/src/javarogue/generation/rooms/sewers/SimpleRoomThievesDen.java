package javarogue.generation.rooms.sewers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javarogue.generation.rooms.Room;
import javarogue.generation.rooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class SimpleRoomThievesDen implements Room {
	
	private SimpleRoom base;
	private Map<Position, Tile> objects;
	
	public SimpleRoomThievesDen(SimpleRoom base) {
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
		// Add 3 - 6 thieves and 2 - 3
		int thieves = 3 + new Random().nextInt(3);
		int chests = 2 + new Random().nextInt(1);
		// Select random floor and place
		for (int i = 0; i < thieves; i++) {
			Position random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
			this.objects.put(random, Tile.ENEMY_3);
		}
		for (int i = 0; i < chests; i++) {
			Position random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
			this.objects.put(random, Tile.CHEST);
		}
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
	
	
}
