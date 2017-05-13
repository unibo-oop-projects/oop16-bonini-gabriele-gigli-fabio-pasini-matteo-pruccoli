package graphics;

import java.awt.Dimension;

public interface Sprite {

    int[] getPixels();

    void setPixels(int[] pixels);

    Dimension getDimension();

}