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
	
	//TERRENI GRASS/SAND
    public static final SpriteImpl GRASS = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 0);
    public static final SpriteImpl GRASS2 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 0);
    public static final SpriteImpl GRASS3 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 0);
    public static final SpriteImpl GRASS4 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 0);
    public static final SpriteImpl GRASSWATERN =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 3);
    public static final SpriteImpl GRASSWATERE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 4);
    public static final SpriteImpl GRASSWATERS = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 5);
    public static final SpriteImpl GRASSWATERW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 4);
    public static final SpriteImpl GRASSWATERNE =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 3);
    public static final SpriteImpl GRASSWATERNW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 3);
    public static final SpriteImpl GRASSWATERSE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 5);
    public static final SpriteImpl GRASSWATERSW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 5);
    public static final SpriteImpl GRASSWATERNE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 4);
    public static final SpriteImpl GRASSWATERNW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 4);
    public static final SpriteImpl GRASSWATERSE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 3);
    public static final SpriteImpl GRASSWATERSW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 3);
    public static final SpriteImpl GRASSWATERSPRITES[] = {GRASSWATERN,GRASSWATERE,GRASSWATERS,GRASSWATERW,GRASSWATERNE,GRASSWATERNW,GRASSWATERSE,GRASSWATERSW,GRASSWATERNE1,GRASSWATERNW1,GRASSWATERSE1,GRASSWATERSW1};
    
    public static final SpriteImpl GRASSSANDN = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 6, 6);
    public static final SpriteImpl GRASSSANDE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 7);
    public static final SpriteImpl GRASSSANDS = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 6, 8);
    public static final SpriteImpl GRASSSANDW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 7);
    public static final SpriteImpl GRASSSANDNE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 6);
    public static final SpriteImpl GRASSSANDNW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 6);
    public static final SpriteImpl GRASSSANDSE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 8);
    public static final SpriteImpl GRASSSANDSW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 8);
    public static final SpriteImpl GRASSSANDNE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 8);
    public static final SpriteImpl GRASSSANDNW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 8);
    public static final SpriteImpl GRASSSANDSE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 7);
    public static final SpriteImpl GRASSSANDSW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 7);
    public static final SpriteImpl GRASSSANDSPRITES[] = {GRASSSANDN,GRASSSANDE,GRASSSANDS,GRASSSANDW,GRASSSANDNE,GRASSSANDNW,GRASSSANDSE,GRASSSANDSW,GRASSSANDNE1,GRASSSANDNW1,GRASSSANDSE1,GRASSSANDSW1};

    public static final SpriteImpl SAND1 =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 2);
    public static final SpriteImpl SAND2 =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 6, 2);
    public static final SpriteImpl SAND3 =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 2);
    public static final SpriteImpl SAND4 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 6);
    public static final SpriteImpl SANDWATERN = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 6, 3);
    public static final SpriteImpl SANDWATERE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 4);
    public static final SpriteImpl SANDWATERS = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 6, 5);
    public static final SpriteImpl SANDWATERW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 4);
    public static final SpriteImpl SANDWATERNE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 3);
    public static final SpriteImpl SANDWATERNW =SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 3);
    public static final SpriteImpl SANDWATERSE = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 7, 5);
    public static final SpriteImpl SANDWATERSW = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 5, 5);
    public static final SpriteImpl SANDWATERNE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 6);
    public static final SpriteImpl SANDWATERNW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 6);
    public static final SpriteImpl SANDWATERSE1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 5);
    public static final SpriteImpl SANDWATERSW1 = SpriteImpl.spriteFromSpritesheet(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 4, 5);
    public static final SpriteImpl SANDWATERSPRITES[] = {SANDWATERN,SANDWATERE,SANDWATERS,SANDWATERW,SANDWATERNE,SANDWATERNW,SANDWATERSE,SANDWATERSW,SANDWATERNE1,SANDWATERNW1,SANDWATERSE1,SANDWATERSW1};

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
	
	//WATER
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
