package util;

import java.util.ArrayList;
import java.util.List;

public class LightTile extends Vector2Impl<Integer>{

    double intensity;
    public static List<LightTile> lightTiles = new ArrayList<>();

    public LightTile(int x, int y, double intensity) {
        super(x, y);
        this.intensity = intensity;
    }

    public double getIntensity() {
        return intensity;
    }

    public void setIntensity(double intensity) {
        this.intensity = intensity;
    }

}
