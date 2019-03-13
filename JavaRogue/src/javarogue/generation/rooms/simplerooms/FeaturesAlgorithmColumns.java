package javarogue.generation.rooms.simplerooms;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class FeaturesAlgorithmColumns implements FeaturesAlgorithm {

	private Matrix<Tile> roomMatrix;
	
	@Override
	public void setReferenceRoom(Matrix<Tile> room) {
		this.roomMatrix = room;
	}

	// Put lines of 1x1 columns with 1 margin from the wall.
	@Override
	public void addFeatures() {
		// Generate room parameters
		int doors = 1 + new Random().nextInt(4);
		int columnRows = 1 + new Random().nextInt(4); 
		// Make columns
		for(int i = 0; i < columnRows; i++) {
			// Select column line origin from a randomly chosen corner
			int corner = new Random().nextInt(4);
			Position origin = this.selectOrigin(corner);
			// Draw column line
			this.drawLine(origin, corner);
		}
		// Make doors
		for(int i = 0; i < doors; i++) {
			
		}
	}
	
	private Position selectOrigin(int corner) {
		switch (corner) {
		//NW
		case 0: return new Position(2, 2);
		//NE
		case 1: return new Position(2, this.roomMatrix.getCols() - 3); 
		//SW
		case 2: return new Position(this.roomMatrix.getRows() - 3, 2);
		//SE
		case 3: return new Position(this.roomMatrix.getRows() - 3, this.roomMatrix.getCols() - 3);
			
		default: return null;
		}
	}
	
	private void drawLine(Position Origin, int corner) {
		
	}
}
