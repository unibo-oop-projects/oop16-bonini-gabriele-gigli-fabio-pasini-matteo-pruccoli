package graphics;
/**
 * Implementazione della classe SpriteSheetImpl
 *
 */

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class SpriteSheetImpl implements SpriteSheet {

    public final int width, height;
    private int[] pixels;
    private SpriteImpl[] sprites;

    public static final SpriteSheetImpl TILESET = new SpriteSheetImpl("/spritesheets/tileset.png", 128, 128);
	//METTERE O NO? public static final SpriteSheetImpl TORCHFLAME = new SpriteSheetImpl(TILESET, 4, 1, 1, 2, 8, 8);
	
	
    public SpriteSheetImpl(String path, int width, int height) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        load(path);
    }

    @Override
    public int[] getPixels() {
        return pixels;
    }

    private void load(String path) {
        BufferedImage image;
        try {
            image = ImageIO.read(SpriteSheetImpl.class.getResource(path));
            image.getRGB(0, 0, image.getWidth(), image.getHeight(), pixels, 0, image.getWidth());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public SpriteImpl[] getSprites() {
        return sprites;
    }

}
