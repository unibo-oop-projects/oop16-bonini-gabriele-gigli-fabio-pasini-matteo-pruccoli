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

	 ////  FAI UN COMMIT CON AGGIUNTO PLAYER IN RES e AGGIUNTO QUI
    public static final SpriteSheetImpl TILESET = new SpriteSheetImpl("/spritesheets/tileset.png", 128, 128);
	public static SpriteSheet PLAYER = new SpriteSheet("/spritesheets/player.png", 64, 240);
    public static SpriteSheet PLAYER_DOWN = new SpriteSheet(PLAYER, 0, 0, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_UP = new SpriteSheet(PLAYER, 1, 0, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_LEFT = new SpriteSheet(PLAYER, 2, 0, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_RIGHT = new SpriteSheet(PLAYER, 3, 0, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_SWIMMING_DOWN = new SpriteSheet(PLAYER, 0, 4, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_SWIMMING_UP = new SpriteSheet(PLAYER, 1, 4, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_SWIMMING_LEFT = new SpriteSheet(PLAYER, 2, 4, 1, 4, 16, 16);
    public static SpriteSheet PLAYER_SWIMMING_RIGHT = new SpriteSheet(PLAYER, 3, 4, 1, 4, 16, 16);
	
	//public static final SpriteSheetImpl TORCHFLAME = new SpriteSheetImpl(TILESET, 4, 1, 1, 2, 8, 8);
	//public static SpriteSheetImpl WATER = new SpriteSheetImpl(TILESET, 0, 1, 4, 1, 8, 8);
	
	
	
    
	
	
     public SpriteSheetImpl(SpriteSheetImpl sheet, int xc, int yc, int width, int height, int spriteWidth, int spriteHeight) {
        this.width = width * spriteWidth;
        this.height = height * spriteHeight;
        pixels = new int[this.width * this.height];
        for (int y = 0; y < this.height; y++) {
            int yp = yc * spriteHeight + y;
            for (int x = 0; x < this.width; x++) {
                int xp = xc * spriteWidth + x;
                pixels[x + y * this.width] = sheet.pixels[xp + yp * sheet.width];
            }
        }
        int frame = 0;
        sprites = new SpriteImpl[width * height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int[] spritePixels = new int[spriteWidth * spriteHeight];
                for (int y1 = 0; y1 < spriteHeight; y1++) {
                    for (int x1 = 0; x1 < spriteWidth; x1++) {
                        spritePixels[x1 + y1 * spriteWidth] = pixels[(x1 + x * spriteWidth) + (y1 + y * spriteHeight) * this.width];
                    }
                }
                SpriteImpl sprite =  SpriteImpl.spriteFromPixels(spritePixels, spriteWidth, spriteHeight);
                sprites[frame++] = sprite;
            }
        }
    }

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
