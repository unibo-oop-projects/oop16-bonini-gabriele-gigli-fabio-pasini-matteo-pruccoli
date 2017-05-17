package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;
/**
 * Implementazione pozione grande.
 */
public class BigPotion extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public BigPotion(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.BIGPOTION;
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public BigPotion(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}