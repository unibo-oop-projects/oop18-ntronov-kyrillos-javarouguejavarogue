package javarogue.tileengine;

import javarogue.config.ConfigView;
import javarogue.utility.Position;

/**
 * 
 * The collection of possible tiles to be "cut" out of the tileset. The
 * implementation is image-independent as long as the new tileset image respects
 * the same grid order of tile types. Use the handy getOrigin() function to get
 * the upper-right corner in the image. Config must be initialized prior to any
 * tile operation!
 *
 */
public enum Tile {

	VOID{
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
	},
	CORNER_NW{

		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	WALL_N{

		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	CORNER_NE{

		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	BLOCK{

		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 4;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	STAIRS_DOWN{

		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	WALL_W{

		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	FLOOR{

		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	WALL_E{

		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	DOOR_VERT{

		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 4;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	STAIRS_UP{

		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	CORNER_SW{

		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	WALL_S{

		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	CORNER_SE{

		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	DOOR_HORZ{

		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 4;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	},
	WATER{

		@Override
		public Position getOrigin() {
			int tilesetRow = 3;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * ConfigView.tileSize, tilesetRow * ConfigView.tileSize);
		}
		
	};

	/**
	 * 
	 * @return The origin (upper-right corner) of the tile relative to the tileset.
	 *         It respects the tile size provided in the Config.
	 */
	public abstract Position getOrigin();

}
