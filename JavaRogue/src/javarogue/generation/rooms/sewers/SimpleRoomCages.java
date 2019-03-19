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

public class SimpleRoomCages implements Room {
	private SimpleRoom base;
	private Map<Position, Tile> objects;
	
	public SimpleRoomCages(SimpleRoom base) {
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
		// Select random floor and place
		for(Position p : this.getFloor()) {
			int roll = new Random().nextInt(3);
			if(roll == 0) {
				this.objects.put(p, Tile.OBJECT_3);
			}		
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
