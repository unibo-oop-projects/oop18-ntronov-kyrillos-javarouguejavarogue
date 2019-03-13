package javarogue.generation.rooms.simplerooms;

import java.util.Map;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class FeaturesAlgorithmBridge implements FeaturesAlgorithm {

	private Matrix<Tile> room;
	
	@Override
	public void setReferenceRoom(Matrix<Tile> room) {
		this.room = room;
	}

	@Override
	public void addFeatures() {
		// TODO Auto-generated method stub
		
	}
	
}
