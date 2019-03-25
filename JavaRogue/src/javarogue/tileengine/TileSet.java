package javarogue.tileengine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javarogue.config.ConfigGraphics;
import javarogue.utility.Position;

/**
 * 
 * Handles the operations on the tileset. Must be built with a path to the
 * tileset prior to any operations. Can return the cropped image of a tile for
 * rendering.
 *
 */
public class TileSet {

	// The tileset loaded as a JavaFX image.
	private Image tileset;
	// Tileset size constants.
	// IMPORTANT: Remember to update once the tileset size has been finalized.
	private final int tilesetWidth = 128 * ConfigGraphics.rasterScale;
	private final int tilesetHeight = 128 * ConfigGraphics.rasterScale;

	/**
	 * Loads a tileset.
	 * 
	 * @param path The path to the tileset image.
	 * @throws FileNotFoundException
	 */
	public TileSet(String path) {
		// Tries to load a tileset, if fails, launches the exception and crashes.
		try {
			this.tileset = new Image(new FileInputStream(new File(path)), this.tilesetWidth, this.tilesetHeight, true,
					true);
		} catch (FileNotFoundException e) {
			throw new IllegalStateException("Tileset not found!");
		}
	}

	/**
	 * Returns a cropped image of the passed tile. Tile cropping coordinates are
	 * handled by the Tile and tile size by GameConfig.
	 * 
	 * @param tile The tile to be "cut" out.
	 * @return The cropped image of a tile.
	 */
	public Image getTile(Tile tile) {
		Position origin = tile.getOrigin();
		return new WritableImage(tileset.getPixelReader(), origin.getX()  * ConfigGraphics.rasterScale, origin.getY()  * ConfigGraphics.rasterScale, ConfigGraphics.tileSize * ConfigGraphics.rasterScale,
				ConfigGraphics.tileSize * ConfigGraphics.rasterScale);
	}

}
