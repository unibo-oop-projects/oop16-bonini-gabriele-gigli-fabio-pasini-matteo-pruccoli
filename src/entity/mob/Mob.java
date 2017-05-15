package entity.mob;

import entity.Entity;
import graphics.Sprite;
import java.awt.Rectangle;
import util.Vector2;

/**
 * Interfaccia di un menu generico.
 */
public interface Mob extends Entity {
    /**
     * . Funzione che permette al Mob di muoversi
     * 
     * @param pos
     *            vettore con coordinate del mob
     * @param knockback
     *            contraccolpo
     */
    void move(final Vector2<Integer> pos, final boolean knockback);

    /**
     * . chiama la sprite del corpo del mob in base alla luce e se � colpito
     * 
     * @param editor
     *            variabile per l'editor
     */
    void renderBodies(final boolean editor);

    /**
     * . chiama la sprite della testa del mob in base alla luce e se � colpito
     * 
     * @param editor
     *            variabile per l'editor
     */
    void renderHeads(final boolean editor);

    /**
     * .
     * 
     * @returnritorna la sprite animata del mob
     */
    Sprite getAnimationSprite();

    int getRenderXOffset();

    int getHealth();

    /**
     * . setter per la vita
     * 
     * @param health
     *            intero per la vita
     */
    void setHealth(final int health);

    /**
     * . setter se il mob � stato danneggiato
     * 
     * @param isDamaged
     *            boolean per sapere se danneggiato
     */
    void setDamaged(final boolean isDamaged);

    /**
     * . setter per il tempo in cui � danneggiato
     * 
     * @param timer
     *            intero per il tempo di danneggiamento
     */
    void setDamagedTimer(final int timer);

    /**
     * . setter per il danno corpo a corpo del mob
     * 
     * @param danno
     *            intero del danno
     */
    void setDamage(final int danno);

    void setSkin(int skin);

}
