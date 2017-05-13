package util;

import java.util.ArrayList;
import java.util.List;

public class LightTile extends Vector2Impl<Integer> {

    double intensity;
    public static List<LightTile> lightTiles = new ArrayList<>();

    public LightTile(final Vector2<Integer> position, final double intensity) {
        super(position);
        this.intensity = intensity;
    }

    public double getIntensity() {
        return intensity;
    }

    public void setIntensity(final double intensity) {
        this.intensity = intensity;
    }

}
