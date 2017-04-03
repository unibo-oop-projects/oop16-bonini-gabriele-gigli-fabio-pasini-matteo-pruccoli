package graphics;
/**
 * Implementazione della classe SpriteImpl
 *
 */

public class SpriteImpl implements Sprite {

    public final int width;
    public final int height;
    private int[] pixels;
    protected SpriteSheetImpl sheet;

	//Lista delle sprite:
    public static final SpriteImpl VOID = new SpriteImpl(8, 8, 0x000000);
    public static final SpriteImpl GRASS = new SpriteImpl(SpriteSheetImpl.TILESET, 8, 8, 0, 0);


    public SpriteImpl(SpriteSheetImpl sheet, int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        this.sheet = sheet;
        loadFromSheet(x * width, y * height);
    }

    public SpriteImpl(int width, int height, int color) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        for (int i = 0; i < width * height; i++) {
            pixels[i] = color;
        }
    }




    private void loadFromSheet(int xp, int yp) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[x + y * width] = sheet.getPixels()[(x + xp) + (y + yp) * sheet.width];
            }
        }
    }


    @Override
    public int[] getPixels() {
        return pixels;
    }

    @Override
    public void setPixels(int[] pixels) {
        this.pixels = pixels;
    }
}
