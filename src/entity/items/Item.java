package entity.items;

import entity.Entity;

/**
 * Interfaccia di items
 */
public interface Item extends Entity {
    
	/**
	 * update del item
	 */
    void update();

    /**
     * render del item
     */
    void render();
    
    boolean isSolid();
    
    int getLevelColor();

    String getName();
}
