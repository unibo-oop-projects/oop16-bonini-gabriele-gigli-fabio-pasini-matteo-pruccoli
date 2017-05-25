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
    
    void setDimension(Dimension dimension);
    
    Dimension getDimension();
    
    Vector2<Integer> getRenderOffset();
    
    void setRenderOffset(Vector2<Integer> offset);
        
    
}