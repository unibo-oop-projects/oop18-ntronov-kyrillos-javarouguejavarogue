package javarogue.test.generation;

import static org.junit.Assert.assertTrue;

import java.util.Random;

import org.junit.Test;

import javarogue.generation.rooms.SimpleRoom;
import javarogue.tileengine.Tile;
import javarogue.utility.Matrix;
import javarogue.utility.Position;

public class RoomGenerationTest {

	// -- Room Generation Tests --
	
	// Minimum room size: 6 x 6
	// Maximum room size: 8 x 8
	
	@Test
	public void testRoomCanBeGenerated() {
		// Test whether a room can be generated in:
		// 6x6, 8x8, 7x6, 9x9 space
		Matrix<Tile> map = new Matrix<>(7, 7);
		SimpleRoom room = new SimpleRoom(new Position(0, 0), map, new Random());
		System.out.println(room.getTileCoordinates());
		while(!room.canBeGenerated()) {
			room = new SimpleRoom(new Position(0, 0), map, new Random());
		}
		assertTrue(room.canBeGenerated());
	}
	
	@Test
	public void testRoomCanNotBeGenerated() {
		assertTrue(false);
	}
	
	@Test
	public void testRoomTiles() {
		assertTrue(false);
	}
	
}
