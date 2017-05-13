package graphics;

import java.awt.Dimension;

public interface SpriteSheet {

    int[] getPixels();

    Sprite[] getSprites();

    Dimension getDimension();

}