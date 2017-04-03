package it.prucco.pprroovvaa.graphics;

public interface Screen {

    void render(int xp, int yp, SpriteImpl sprite, double intensity, boolean damaged);

    void renderHud(int health, int maxHealth);

    void renderFont(int xp, int yp, SpriteImpl character, int color);

    void setOffset(int xOffset, int yOffset);

    int[] getPixels();

    void setPixels(int i, int color);

}