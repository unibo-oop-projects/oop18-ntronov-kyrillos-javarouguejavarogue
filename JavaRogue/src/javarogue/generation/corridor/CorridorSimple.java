package javarogue.generation.corridor;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class CorridorSimple implements Corridor {

	private Matrix<Tile> map;
	private Position origin;
	private Position destination;
	
	@Override
	public void setReferenceTileMap(Matrix<Tile> map) {
		this.map = map;
	}

	@Override
	public void setOrigin(Position origin) {
		this.origin = origin;
	}

	@Override
	public void setDestination(Position destination) {
		this.destination = destination;
	}

	@Override
	public void generate() {
		// TODO Auto-generated method stub
		
	}

}
