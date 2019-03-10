package javarogue.tileengine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javarogue.config.Config;
import javarogue.utility.Position;

public class TileSet {

	private Image tileset;

	public TileSet(String path) {
		try {
			//TODO remember to set tileset image size. Possibly scale it up for better image sampling.
			this.tileset = new Image(new FileInputStream(new File(path)), 64, 48, true, true);
		} catch (FileNotFoundException e) {
			System.err.println("Tileset not found!");
			System.exit(-1);
		}
	}

	public Image getTile(Tile tile) {
		Position origin = tile.getOrigin();
		return new WritableImage(tileset.getPixelReader(), origin.getX(), origin.getY(), Config.tileSize, Config.tileSize);
	}

}
