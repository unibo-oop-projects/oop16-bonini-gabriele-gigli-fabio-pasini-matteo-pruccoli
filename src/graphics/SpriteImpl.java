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
	private static final int DIMENS = 8; //Dimesione standard di 8pixel  (possibili modifiche future)..
	
	
	//Lista delle sprite:
    public static final SpriteImpl VOID = new SpriteImpl(DIMENS, DIMENS, VOIDCOLOR);
    public static final SpriteImpl GRASS1 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 0);
	public static final SpriteImpl GRASS2 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 0);
    public static final SpriteImpl GRASS3 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 0);
    public static final SpriteImpl GRASS4 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 0);
	
	public static final SpriteImpl WAT1 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 0, 1);
	public static final SpriteImpl WAT2 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 1, 1);
    public static final SpriteImpl WAT3 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 2, 1);
    public static final SpriteImpl WAT4 = new SpriteImpl(SpriteSheetImpl.TILESET, DIMENS, DIMENS, 3, 1);
	
	

//COSTRUTTORI SpriteImpl: da sistemare con Builder BUILDER DA FARE
    public SpriteImpl(SpriteSheetImpl sheet, int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        this.sheet = sheet;
        loadFromSheet(x * width, y * height);
    }                //     : 1    //  

    public SpriteImpl(int width, int height, int color) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        for (int i = 0; i < width * height; i++) {
            pixels[i] = color;
        }
    }  				 //     : 2    //  

 public SpriteImpl(int[] pixels, int width, int height) {
        this.width = width;
        this.height = height;
        this.pixels = pixels;
    } 			 //      3    //  

    public SpriteImpl(SpriteSheetImpl sheet, int width, int height) {
        this.width = width;
        this.height = height;
        this.sheet = sheet;
    }				 //      4    //  
		
    public SpriteImpl(SpriteImpl sprite, int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
        loadFromSprite(x * width, y * height, sprite);
    }					 //     5    //  

//LOAD: FromSheet & FromSprite (da sistemare se possibile)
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
}
