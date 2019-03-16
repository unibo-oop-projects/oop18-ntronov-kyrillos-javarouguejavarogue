package javarogue.generation.rooms;

import java.util.List;
import java.util.Map;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

/**
 * 
 * 
 *
 */
public interface Room {

	public boolean canBeGenerated();

	public void generate();
	
	public void setReferenceTileMap(Matrix<Tile> map);
	
	public void setOrigin(Position origin);
		
	public Map<Position, Tile> getTileCoordinates();
	
	public Map<Position, Tile> getObjectCoordinates();
	
	public List<Position> getFloor();
		
}
