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

    private static final int VOIDCOLOR = 0x000000;
    private static final int DIMENS = 8; // Dimesione standard di 8pixel
                                         // (possibili modifiche future)..

    // Lista delle sprite:
    public static final SpriteImpl VOID = SpriteImpl.spriteFromColor(DIMENS, DIMENS, VOIDCOLOR);
    public static final SpriteImpl GRASS = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 0);
    public static final SpriteImpl GRASS2 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 0);
    public static final SpriteImpl GRASS3 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 0);
    public static final SpriteImpl GRASS4 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 0);
	
	//ROCK, FLOWER e TREE
	public static final SpriteImpl ROCK = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 0);
    public static final SpriteImpl FLOWER = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 0);
	public static final SpriteImpl TREETRUNK = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 2);
    public static final SpriteImpl TREETOP = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET,16, 16, 3, 0);
	
    //TORCIA: Da modificare, animata
	public static final SpriteImpl TORCH =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 2);
    public static final AnimatedSprite TORCHFLAME1 = AnimatedSprite.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS,DIMENS, 4, 1);
    public static final AnimatedSprite TORCHFLAME2 = AnimatedSprite.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS,DIMENS, 4, 2);

	
	//Projectile, heart e potion
    public static final SpriteImpl PROJECTILE = SpriteImpl.spriteFromColor(4, 4, VOIDCOLOR);
    public static final SpriteImpl HEART =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET,9, DIMENS, 2, 2);
    public static final SpriteImpl POTION =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET,DIMENS,DIMENS, 5, 1);
	
	
    public static final SpriteImpl WAT = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 1);
    public static final SpriteImpl WAT2 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 1);
    public static final SpriteImpl WAT3 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 1);
    public static final SpriteImpl WAT4 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 1);

    public SpriteImpl(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public static SpriteImpl spriteFromSpritesheet(SpriteSheetImpl sheet, int width, int height, int x, int y) {
        SpriteImpl s = new SpriteImpl(width, height);
        s.setPixels(new int[width * height]);
        s.setSpritesheet(sheet);
        s.loadFromSheet(x * width, y * height);
        return s;
    }

    public static SpriteImpl spriteFromColor(int width, int height, int color) {
        SpriteImpl s = new SpriteImpl(width, height);
        s.setPixels(new int[width * height]);
        for (int i = 0; i < width * height; i++) {
            s.setPixel(i, color);
        }
        return s;
    }

    public static SpriteImpl spriteFromPixels(int[] pixels, int width, int height) {
        SpriteImpl s = new SpriteImpl(width, height);
        s.setPixels(pixels);
        return s;
    }

    /*
     * public static SpriteImpl spriteFromFullSpritesheet(SpriteSheetImpl sheet,
     * int width, int height) { SpriteImpl s = new SpriteImpl(width, height);
     * s.setSpritesheet(sheet); return s; }
     */

    public static SpriteImpl spriteFromSprite(SpriteImpl sprite, int width, int height, int x, int y) {
        SpriteImpl s = new SpriteImpl(width, height);
        s.setPixels(new int[width * height]);
        s.setPixels(new int[width * height]);
        s.loadFromSprite(x * width, y * height, sprite);
        return s;
    }

    private void loadFromSheet(int xp, int yp) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[x + y * width] = sheet.getPixels()[(x + xp) + (y + yp) * sheet.width];
            }
        }
    }

    private void loadFromSprite(int xp, int yp, SpriteImpl sprite) {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[x + y * width] = sprite.pixels[(x + xp) + (y + yp) * width];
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

    public void setPixel(int i, int color) {
        this.pixels[i] = color;
    }

    public void setSpritesheet(SpriteSheetImpl sheet) {
        this.sheet = sheet;
    }
}
