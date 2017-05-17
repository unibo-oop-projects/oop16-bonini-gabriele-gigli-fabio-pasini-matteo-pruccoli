package entity.items;

import entity.Entity;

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
}