package javarogue.tileengine;

import javarogue.config.ConfigView;
import javarogue.utility.Position;

/**
 * 
 * WIP
 *
 */
@Deprecated
public enum TileGrey {
	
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
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	WALL_N{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	CORNER_NE{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	BLOCK{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	STAIRS_DOWN{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	WALL_W{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	FLOOR{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	WALL_E{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	DOOR_VERT{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	STAIRS_UP{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	CORNER_SW{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	WALL_S{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	CORNER_SE{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	},
	DOOR_HORZ{

		@Override
		public Position getOrigin() {
			// TODO Auto-generated method stub
			return null;
		}
		
	};

	/**
	 * 
	 * @return The origin (upper-right corner) of the tile relative to the tileset.
	 *         It respects the tile size provided in the Config.
	 */
	public abstract Position getOrigin();
	
}
