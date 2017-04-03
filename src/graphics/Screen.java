package graphics;

public interface Screen {

    void render(int xp, int yp, SpriteImpl sprite);

    void setOffset(int xOffset, int yOffset);

    int[] getPixels();

    void setPixels(int i, int color);

}