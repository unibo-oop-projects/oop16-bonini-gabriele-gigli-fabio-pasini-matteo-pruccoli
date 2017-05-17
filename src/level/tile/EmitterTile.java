package level.tile;

import java.util.Optional;

import graphics.Sprite;
import level.Level;
import util.LightTile;
import util.Vector2;
import util.Vector2Impl;

/** Classe EmitterTile. */
public class EmitterTile extends BasicTile {

    private int lightRadius;
    private static final double LUMINOSITY_MULTIPLICATOR = 0.9;

    /**
     * Crea una EmitterTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     * @param lightRadius
     *            Raggio luminoso.
     */
    public EmitterTile(final String name, final int levelColor, final Sprite sprite, final int lightRadius) {
        super(name, levelColor, sprite);
        setEmitter(true);
        setSolid(true);
        this.lightRadius = lightRadius;
    }

    /**
     * Ritorna il raggio luminoso della tile.
     * 
     * @return Raggio per cui si estende la luce emessa dalla tile.
     */
    public int getLightRadius() {
        return lightRadius;
    }

    @Override
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        LightTile l, l1;
        double maxDistance, distance, intensity;
        maxDistance = lightRadius + (lightRadius / 2);
        for (int i = -lightRadius; i <= lightRadius; i++) {
            for (int i2 = -lightRadius; i2 <= lightRadius; i2++) {
                distance = Math.abs(i) + Math.abs(i2);
                if (distance <= maxDistance) {
                    l = new LightTile(new Vector2Impl<Integer>(position.getX() + i2, position.getY() + i),
                            (distance / maxDistance) * LUMINOSITY_MULTIPLICATOR);
                } else {
                    l = new LightTile(new Vector2Impl<Integer>(position.getX() + i2, position.getY() + i), 1);
                }
                if (LightTile.getLightTiles().contains(l)) {
                    l1 = LightTile.getLightTiles().get(LightTile.getLightTiles().indexOf(l));
                    LightTile.getLightTiles().remove(l1);
                    intensity = (1 - l.getIntensity()) + (1 - l1.getIntensity());
                    l1.setIntensity(1 - (intensity > 1 ? 1 : intensity));
                    LightTile.getLightTiles().add(l1);
                } else {
                    LightTile.getLightTiles().add(l);
                }
            }
        }
        for (LightTile c : LightTile.getLightTiles()) {
            if (!c.equals(position) && !(level.getTile(c) instanceof EmitterTile)) {
                level.getTile(c).render(c, level, Optional.of(c.getIntensity()));
            }
        }
    }

}
