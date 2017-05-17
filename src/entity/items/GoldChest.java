package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Gold chest.
 */
public class GoldChest extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public GoldChest(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.CHEST;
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
    public GoldChest(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                // boh WIN THE GAME
                SpriteImpl.CHEST.update();

                // Compare un font che dice : +20 normal + 10 super
                // Dopo un timer viene rimosso
                // setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}
