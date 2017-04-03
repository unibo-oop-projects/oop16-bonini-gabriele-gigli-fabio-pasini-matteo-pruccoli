package graphics;
/**
 * Implementazione di Screen,e void render
 *
 */
import game.Game;

public class ScreenImpl implements Screen {

    public final int width;
    public final int height;
    private int[] pixels;
    private int xOffset;  //da sistemare con Vector??
    private int yOffset;
    
    private static final int BACKCOLOR = 0xFFFF00FF;
    
    private static final ScreenImpl SINGLETON = new ScreenImpl(Game.width, Game.height);

    private ScreenImpl(int width, int height) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
    }

    public static ScreenImpl getScreen() {
        return SINGLETON;
    }

    @Override
	//Render: da aggiungere intensità e danneggiamento(?)
    public void render(int xp, int yp, SpriteImpl sprite) {  
        xp -= xOffset;
        yp -= yOffset;
        for (int y = 0; y < sprite.height; y++) {
            int ya = y + yp;
            for (int x = 0; x < sprite.width; x++) {
                int xa = x + xp;
                if (xa < -sprite.width || xa >= width || ya < 0 || ya >= height) {
                    break;
                }
                if (xa < 0) {
                    xa = 0;
                }
                if (ya < 0) {
                    ya = 0;
                }
                int col = sprite.getPixels()[x + y * sprite.width];
                if (col != BACKCOLOR) {
                    pixels[xa + ya * width] = col;
                }
            }
        }
    }

   

    @Override
    public void setOffset(int xOffset, int yOffset) {
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    @Override
    public int[] getPixels() {
        return pixels;
    }

    @Override
    public void setPixels(int i, int color) {
        pixels[i] = color;
    }

}