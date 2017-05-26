package entity.items;

import java.awt.Dimension;

import entity.Entity;
import util.Vector2;

/**
 * Interfaccia di items.
 */
public interface Items extends Entity {

    /**
     * update del item.
     */
    void update();

    /**
     * render del item.
     */
    void render();

    /**
     * 
     * @return se è solido
     */
    boolean isSolid();

    /**
     * 
     * @return il colore per lo spawn
     */
    int getLevelColor();

    /**
     * 
     * @return il nome associato
     */
    String getName();

    /**
     * @return la dimensione
     */
    Dimension getDimension();

    /**
     * @return l'offset
     */
    Vector2<Integer> getOffset();

}