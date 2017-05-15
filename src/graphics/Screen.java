package graphics;

import java.awt.Dimension;

import util.Vector2;

public interface Screen {

    void render(Vector2<Integer> position, Sprite sprite, double intensity, boolean damaged, boolean fixed);

    void renderHud(int health, int maxHealth);

    void renderFont(Vector2<Integer> position, Sprite character, int color);

    void setOffset(Vector2<Integer> offset);

    int[] getPixels();

    int[] getOriginalPixels();

    void setPixels(int i, int color);

    Dimension getDimension();

}