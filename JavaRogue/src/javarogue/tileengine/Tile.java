package javarogue.tileengine;

import javarogue.config.Config;
import javarogue.utility.Position;

public enum Tile {

	VOID {
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	DEBUG {
		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	FLOOR_GREY {
		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	WALL_GREY_N {
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	WALL_GREY_E {
		@Override
		public Position getOrigin() {
			int tilesetRow = 1;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	WALL_GREY_S {
		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	WALL_GREY_W {
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 1;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	CORNER_GREY_NW {
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	CORNER_GREY_NE {
		@Override
		public Position getOrigin() {
			int tilesetRow = 0;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	CORNER_GREY_SW {
		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 0;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	CORNER_GREY_SE {
		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 2;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	},
	DOOR {
		@Override
		public Position getOrigin() {
			int tilesetRow = 2;
			int tilesetColumn = 3;
			return new Position(tilesetColumn * Config.tileSize, tilesetRow * Config.tileSize);
		}
	};
		
	/**
	 * 
	 * @return origin (upper-right corner) of the tile relative to the tileset.
	 */
	public abstract Position getOrigin();
	
}
