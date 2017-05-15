package level.tile;

import java.util.Optional;

import graphics.Sprite;
import level.Level;
import util.Vector2;

/** Interfaccia Tile. */
public interface Tile {

    /**
     * Funzione eseguita 60 volte al secondo, gestisce la ligica delle tile.
     */
    void update();

    /**
     * Renderizza le tile in una certa posizione e con una certa luminosità.
     * 
     * @param position
     *            Posizione in cui renderizzare la tile.
     * @param level
     *            Livello di apparteneza della tile.
     * @param luminosity
     *            Moltiplicatore di luminosità.
     */
    void render(Vector2<Integer> position, Level level, Optional<Double> luminosity);

    /**
     * Ritorna lo stato di solidità della tile.
     * 
     * @return True se la tile è solida, false altrimenti.
     */
    boolean isSolid();

    /**
     * Ritorna lo stato di emissione della tile.
     * 
     * @return True se la tile emmette luce, false altrimenti.
     */
    boolean isEmitter();

    /**
     * Ritorna lo stato di nuotabilità della tile.
     * 
     * @return True se la tile è nuotabile, false altrimenti.
     */
    boolean isSwimmable();

    /**
     * Setta lo stato di nuotabilità della tile.
     * 
     * @param swimmable
     *            stato di nuotabilità della tile.
     */
    void setSwimmable(boolean swimmable);

    /**
     * Setta lo stato di solidità della tile.
     * 
     * @param solid
     *            stato di solidità della tile.
     */
    void setSolid(boolean solid);

    /**
     * Setta lo stato di emissivitàtà della tile.
     * 
     * @param emitter
     *            stato di emissività della tile.
     */

    void setEmitter(boolean emitter);

    /**
     * Ritorna la sprite associata alla tile.
     * 
     * @return sprite che viene visualizzata quando la tile viene renderizzata.
     */
    Sprite getSprite();

    /**
     * Ritorna il nome associato alla tile.
     * 
     * @return Denominazione della tile.
     */

    String getName();

    /**
     * Setta la sprite della tile.
     * 
     * @param sprite
     *            Sprite da associare alla tile.
     */

    void setSprite(Sprite sprite);

    /**
     * Ritorna il colore che deve essere usato nel file di creazione del livello
     * per associare una posizione ad una tile.
     * 
     * @return Colore associato alla tile.
     */

    int getLevelColor();

}