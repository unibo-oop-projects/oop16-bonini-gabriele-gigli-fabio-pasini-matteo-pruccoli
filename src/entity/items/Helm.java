package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione elmo.
 */
public class Helm extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Helm(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.HELM;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, 8);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public Helm(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                final int cost20 = 20;
                level.getPlayer().setSkin(1);
                level.getPlayer().setDamage(level.getPlayer().getDamage() + cost20);
                level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}
