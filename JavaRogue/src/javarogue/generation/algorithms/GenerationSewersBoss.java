package javarogue.generation.algorithms;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;

public class GenerationSewersBoss implements GenerationAlgorithm {

	private Matrix<Tile> tiles;
	private Matrix<Tile> objects;
	
	@Override
	public Matrix<Tile> generateTiles() {
		// return a special pre-made room.
		// The 30 x 30 dimension is assumed.
		// Initialize matrix
		this.tiles = new Matrix<>(30, 30);
		// Fill with void
		this.tiles.fill(Tile.VOID);
		// Make the boss room
		
		// Return
		return this.tiles;
	}

	@Override
	public Matrix<Tile> generateObjects() {
		this.objects = new Matrix<>(30, 30);
		this.objects.fill(Tile.ALPHA);
		return this.objects;
	}

}
