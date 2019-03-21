package javarogue.generation.corridor;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class CorridorImpl implements Corridor {

	private Matrix<Tile> map;
	private Position origin;
	private Position destination;
	private List<Position> path;

	/**
	 * 
	 * @param origin		Origin of the corridor.
	 * @param destination	Destination if the corridor.
	 * @param map			Tile map in which to generate the corridor
	 */
	public CorridorImpl(Position origin, Position destination, Matrix<Tile> map) {
		this.map = map;
		if(!this.isInBounds(origin)) {
			throw new IllegalArgumentException("Supplied origin is invalid!");
		} else if(!this.isInBounds(destination)) {
			throw new IllegalArgumentException("Supplied destination is invalid");
		}
		this.origin = origin;
		this.destination = destination;
	}

	@Override
	public void generate() {
		// Simply find the shortestPath between origin and destination and draws it
		this.path = this.makePath();
		this.draw(path);
	}

	private void draw(List<Position> path) {
		// Simply iterate the path list and add floor tiles to the map accordingly
		for(Position pos : path) {
			this.map.set(pos.getX(), pos.getY(), Tile.FLOOR);
		}
	}
	
	// BFS search the path. Ignore walls and other obstacles. 
	private List<Position> makePath() {
		// Init path list
		List<Position> path = new LinkedList<>();
		// Make an adjacency list
		Map<Position, List<Position>> adjacency = this.makeAdjacencyList();
		// Mark all the verteces as not visited
		Map<Position, Boolean> visited = this.initVisitedMap();
		// Create a queue for BFS
		Queue<Position> queue = new LinkedList<>();
		// Create a path stack
		Stack<Position> pathStack = new Stack<>();
		// Enqueue the initial node
		queue.add(origin);
		// Add the initial node to the path stack
		pathStack.add(origin);
		// Mark the inital node as visited
		visited.put(origin, true);
		// While queue has elements
		while(!queue.isEmpty()) {
			// Dequeue a node
			Position current = queue.poll();
			// Get all adjacent nodes of current
			List<Position> adj = adjacency.get(current);
            // Iterate over adjacent nodes
			for(Position pos : adj) {
				// If pos hasn't been visited
				if(!visited.get(pos)) {
					// Enqueue
					queue.add(pos);
					// Mark as visited
					visited.put(pos, true);
					// Add to stack
					pathStack.add(pos);
					// TODO make termination better
					if(current.equals(destination)) {
						break;
					}
				}
			}
			
		}
		// BFS complete, now we find the path
		// Set current to destination
		Position candidate;
		Position current = destination;
		// Add destination to the pathStack
		path.add(destination);
		// Iterate over pathStack
		while(!pathStack.isEmpty()) {
			candidate = pathStack.pop();
			// If candidate is a neighbor
			if(this.isNeighbor(current, candidate, adjacency)) {
				// Add it to the path
				path.add(candidate);
				// Update current
				current = candidate;
				// Is path over?
				if(candidate.equals(origin)) {
					return path;
				}
			}
		}
		// Finally, return path
		return path;
	}
	
	private Map<Position, List<Position>> makeAdjacencyList(){
		Map<Position, List<Position>> adjacency = new HashMap<>();
		for(int i = 0; i < this.map.getRows(); i++) {
			for(int j = 0; j < this.map.getCols(); j++) {
				// Init entry
				Position current = new Position(i, j);
				adjacency.put(current, new LinkedList<>());
				// Check neighbors one by one:
				//Up
				if(i - 1 >= 0) {
					adjacency.get(current).add(new Position(i - 1, j));
				}
				//Down
				if (i + 1 < this.map.getRows()) {
					adjacency.get(current).add(new Position(i + 1, j));
				}
				// Left
				if (j - 1 >= 0) {
					adjacency.get(current).add(new Position(i, j - 1));
				}
				// Right
				if (j + 1 < this.map.getCols()) {
					adjacency.get(current).add(new Position(i, j + 1));
				}
			}
		}
		return adjacency;
	}

	private Map<Position, Boolean> initVisitedMap() {
		Map<Position, Boolean> visited = new HashMap<>();
		// Simply iterate all the node
		for (int i = 0; i < this.map.getRows(); i++) {
			for (int j = 0; j < this.map.getCols(); j++) {
				visited.put(new Position(i, j), false);
			}
		}
		return visited;
	}

	private boolean isNeighbor(Position posA, Position posB, Map<Position, List<Position>> adjacency) {
		return adjacency.get(posA).contains(posB);
	}

	private boolean isInBounds(Position pos) {
		return pos.getX() >= 0 && pos.getY() >= 0 && pos.getX() < this.map.getRows() && pos.getY() < this.map.getCols();
	}
}
