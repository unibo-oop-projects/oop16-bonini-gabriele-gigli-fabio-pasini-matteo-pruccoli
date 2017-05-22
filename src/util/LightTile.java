package util;

import java.util.ArrayList;
import java.util.List;

/** Classe LightTile. */
public class LightTile extends Vector2Impl<Integer> {

    private double intensity;
    private static List<LightTile> lightTiles = new ArrayList<>();

    /**
     * Costruttore per creare un oggetto che rappresenta una tile illuminata
     * data la posizione della tile e l'intensità luminosa.
     * 
     * @param position
     *            Coordinate della tile illuminata.
     * @param intensity
     *            Intensità dell'illuminazione.
     */
    public LightTile(final Vector2<Integer> position, final double intensity) {
        super(position);
        if (intensity > 1.0 || intensity < 0.0) {
            throw new IllegalArgumentException("L'intensità deve essere compresa tra 0.0 e 1.0");
        }
        this.intensity = intensity;
    }

    /**
     * Ritorna l'intensità dell'illuminazione della tile.
     * 
     * @return Intensità luminosa.
     */
    public double getIntensity() {
        return intensity;
    }

    /**
     * Setta l'intensità dell'illuminazione della tile.
     * 
     * @param intensity
     *            Intensità luminosa della tile.
     */
    public void setIntensity(final double intensity) {
        this.intensity = intensity;
    }

    /**
     * Ritorna una lista statica delle tile illuminate presenti nel livello.
     * 
     * @return Lista contenente le tile illuminate.
     */
    public static List<LightTile> getLightTiles() {
        return lightTiles;
    }

}
