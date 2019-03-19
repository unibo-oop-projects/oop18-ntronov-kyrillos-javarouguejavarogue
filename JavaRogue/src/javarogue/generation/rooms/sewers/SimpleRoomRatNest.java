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

public class SimpleRoomRatNest implements Room {

	private SimpleRoom base;
	private Map<Position, Tile> objects;
	
	public SimpleRoomRatNest(SimpleRoom base) {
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
		// Add 2 - 3 rat nests and 2- 4 rats
		int nests = 2 + new Random().nextInt(1);
		int rats = 2 + new Random().nextInt(2);
		// Select random floor and place
		for (int i = 0; i < nests; i++) {
			Position random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
			this.objects.put(random, Tile.OBJECT_1);
		}
		for (int i = 0; i < rats; i++) {
			Position random = this.getFloor().get(new Random().nextInt(this.getFloor().size()));
			this.objects.put(random, Tile.ENEMY_2);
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
