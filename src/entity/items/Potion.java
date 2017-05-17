package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione pozione normale.
 */
public class Potion extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Potion(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.POTION;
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
    public Potion(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                final int cost30 = 30;
                if (level.getPlayer().getHealth() + cost30 >= level.getPlayer().getMaxHealth()) {
                    level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                } else {
                    level.getPlayer().setHealth(level.getPlayer().getHealth() + cost30);
                }
                setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}