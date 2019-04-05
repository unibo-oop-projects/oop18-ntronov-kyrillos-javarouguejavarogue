package javarogue.ui.game.components;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javarogue.config.ConfigGraphics;
import javarogue.utility.Position;

public class GUI {

	private Image gui;
	private GraphicsContext context;
	
	// TODO implement map with stat enum...
	private Map<Integer, String> text;
	private Font font;
	
	public GUI(GraphicsContext context) {
		this.loadImage();
		this.initText();
		this.context = context;
	}

	public void draw() {
		double width = this.context.getCanvas().getWidth();
		double height = this.context.getCanvas().getHeight();
		this.context.drawImage(this.gui, 0, 0, width, height);
		this.context.setFont(this.font);
		this.context.setFill(Color.WHITE);
		// TODO implement when proper ata is added.
		this.context.fillText(this.text.get(0), 0, ConfigGraphics.resolutionHeight - ConfigGraphics.resolutionHeight / 10);
	}

	private void loadImage() {
		try {
			this.gui = new Image(new FileInputStream(new File("res/GUI.png")), ConfigGraphics.resolutionWidth,
					ConfigGraphics.resolutionHeight, true, true);
		} catch (FileNotFoundException e) {
			throw new IllegalStateException("GUI.png not found!");
		}
	}
	
	private void initText() {
		try {
			this.font = Font.loadFont(new FileInputStream(new File("font/font.ttf")), 32);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.text = new HashMap<>();
		this.text.put(0, "Test");
	}
	
}
