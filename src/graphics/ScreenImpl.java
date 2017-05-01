package graphics;
/**
 * Implementazione di Screen,e void render
 *
 */

import game.Game;
import level.Level;
import util.Color;

public class ScreenImpl implements Screen {

    public final int width;
    public final int height;
    private int[] pixels;
    private int xOffset; // da sistemare con Vector??
    private int yOffset;

    private static final int BACKCOLOR = 0xFFFF00FF;
    private static final int WHITECOLOR = 0xFFFFFF;

    private static final ScreenImpl SINGLETON = new ScreenImpl(Game.WIDTH, Game.HEIGHT);

    private ScreenImpl(int width, int height) {
        this.width = width;
        this.height = height;
        pixels = new int[width * height];
    }

    // Lo screen singleton è privato, e si accede solo chiamando getScreen();
    public static ScreenImpl getScreen() {
        return SINGLETON;
    }

    // Render dell'immagine , con intensità e colore bianco(colpito) in caso di
    // danneggiamento Mob
    public void render(int xp, int yp, SpriteImpl sprite, double intensity, boolean damaged) {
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
                    if (!damaged) {
                        col = Color.alphaBlending(col, 10, intensity); // 10 =
                                                                       // LEVEL
                                                                       // BRIGHTNESS
                                                                       // (mancante)
                    } else {
                        col = WHITECOLOR;// Caso in cui è danneggiato, bianco.
                    }
                    pixels[xa + ya * width] = col;
                }
            }
        }
    }

    // Render dell'Hud(heads-up display), cioè dell'Health(vita player)
    // finisciii
    public void renderHud(int health, int maxHealth) {
        for (int i = 0; i < Math.ceil(health / Math.ceil(maxHealth / 10.0)); i++) {
            for (int y = 0; y < SpriteImpl.HEART.height; y++) {
                for (int x = 0; x < SpriteImpl.HEART.width; x++) {
                    int col = SpriteImpl.HEART.getPixels()[x + y * SpriteImpl.HEART.width];
                    if (col != BACKCOLOR)
                        pixels[x + y * width + (width * 5 + 5 + (10 * i))] = col;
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