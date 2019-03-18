package javarogue.tileengine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javarogue.config.ConfigView;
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
	//IMPORTANT: Remember to update once th tileset size has been finalized.
	private final int tilesetWidth = 128;
	private final int tilesetHeight = 128;

	/**
	 * Loads a tileset.
	 * 
	 * @param path
	 */
	public TileSet(String path) {
		//Tries to load a tileset, if fails, launches the exception and crashes.
		try {
			this.tileset = new Image(new FileInputStream(new File(path)), this.tilesetWidth, this.tilesetHeight, true, true);
		} catch (FileNotFoundException e) {
			System.err.println("Tileset not found!");
			System.exit(-1);
		}
	}

	/**
	 * Returns a cropped image of the passed tile. Tile cropping coordinates are
	 * handled by the Tile enum and tile size by Config. Config must be built prior
	 * to use.
	 * 
	 * @param The tile to be "cut" out.
	 * @return The image of a tile.
	 */
	public Image getTile(Tile tile) {
		Position origin = tile.getOrigin();
		return new WritableImage(tileset.getPixelReader(), origin.getX(), origin.getY(), ConfigView.tileSize,
				ConfigView.tileSize);
	}

}
