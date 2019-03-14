package javarogue.generation.corridor;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class CorridorSimple implements Corridor {

	private Matrix<Tile> map;
	private Position origin;
	private Position destination;

	public CorridorSimple() {

	}

	public CorridorSimple(Matrix<Tile> map, Position origin, Position destination) {
		this.map = map;
		this.origin = origin;
		this.destination = destination;
	}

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
		// Select the start tile and the exit tile
		Position start = this.findEntry(this.origin);
		Position end = this.findEntry(this.destination);
		// If the start or exit tile is blocked, abort corridor
		if (start != null && end != null) {
			List<Position> path = this.makePath(start, end);
			this.draw(path);
		}
	}

	private Position findEntry(Position location) {
		// Simply check the 4 tiles around
		if(!this.neighbors(location).isEmpty()) {
			return this.neighbors(location).get(0);
		} else {
			return null;
		}		
	}

	private void draw(List<Position> path) {
		if(path != null) {
			for(Position p : path) {
				this.map.set(p.getX(), p.getY(), Tile.DEBUG);
			}
		}
	}
	
	/*
	 * Djikstra
	 */
	private List<Position> makePath(Position start, Position end) {
		// Init path
		List<Position> path = new LinkedList<>();
		path.add(start);
		// Make Vertex Set
		Set<Position> vertexSet = new HashSet<>();
		for(int i = 0; i < this.map.getRows(); i++) {
			for(int j = 0; j < this.map.getRows(); j++) {
				vertexSet.add(new Position(i, j));
			}
		}
		// Set pointer
		Position pointer = start;
		// For each vertex
		while(!vertexSet.isEmpty() && !path.contains(end)) {
			Position u = this.minDist(pointer, end);
			while(u == null) {
				u = this.minDist(pointer, end);
				if(u == null) {
					System.out.println("Bounce!" + this.neighbors(pointer));
					u = this.bounce(pointer);
				}
			}
			vertexSet.remove(u);
			path.add(u);
			pointer = u;
		}
		
		// Finally, return
		return path;
	}
	
	// Checks adjacent nodes, chooses the closest non-wall or floor
	private Position minDist(Position current, Position destination) {
		int offsetRows = current.getX() - destination.getX();
		int offsetCols = current.getY() - destination.getY();
		int directionRand = new Random().nextInt(2);
		Direction dir = null;
		// If offsetRows < 0 then direction is Down
		if(directionRand == 0) {
			if (offsetRows <= 0) {
				dir = Direction.DOWN;
			} else {
				dir = Direction.UP;
			}
		} else
		// If offserCols < 0 then direction is Left
		if (directionRand == 1) {
			if (offsetCols <= 0) {
				dir = Direction.LEFT;
			} else {
				dir = Direction.RIGHT;
			}
		}
		return this.getNeighbor(current, dir);
	}
	
	private List<Position> neighbors(Position current){
		int i = current.getX();
		int j = current.getY();
		List<Position> neighbors = new LinkedList<>();
		// Check up
		if(i - 1 >= 0) {
			if(this.map.get(i - 1, j) == Tile.VOID || this.map.get(i - 1, j) == Tile.DEBUG) {
				neighbors.add(new Position(i - 1, j));
			}
		}
		// Check down
		if(i + 1 < this.map.getRows()) {
			if(this.map.get(i + 1, j) == Tile.VOID || this.map.get(i + 1, j) == Tile.DEBUG) {
				neighbors.add(new Position(i + 1, j));
			}
		}
		// Check left
		if(j - 1 >= 0) {
			if(this.map.get(i, j - 1) == Tile.VOID || this.map.get(i, j - 1) == Tile.DEBUG) {
				neighbors.add(new Position(i, j - 1));
			}
		}
		// Check right
		if(j + 1 < this.map.getCols()) {
			if(this.map.get(i, j + 1) == Tile.VOID || this.map.get(i, j + 1) == Tile.DEBUG) {
				neighbors.add(new Position(i, j + 1));
			}
		}
		return neighbors;
	}
	
	private Position getNeighbor(Position current, Direction dir) {
		int i = current.getX();
		int j = current.getY();
		Position pos;
		switch(dir) {
		case UP: pos = new Position(i - 1, j);
		case DOWN: pos = new Position(i + 1, j);
		case LEFT: pos = new Position(i, j + 1);
		case RIGHT: pos = new Position(i, j - 1);
		default: pos = null;
		}
		if(this.neighbors(current).contains(pos)) {
			return pos;
		} else {
			return null;
		}
	}
	
	//Bouces if shortest path is blocked
	private Position bounce(Position pointer) {
		return this.neighbors(pointer).get(new Random().nextInt(this.neighbors(pointer).size()));
	}

	
	private enum Direction {
		UP,
		DOWN,
		LEFT,
		RIGHT;
	}

}
