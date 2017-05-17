package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.SpriteImpl;
import level.LevelImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Pozzo.
 */
public class Well extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Well(final Vector2<Integer> position) {

        super(position, false);
        sprite = SpriteImpl.WELL;
        final int cost14 = 14;
        final int cost10 = 10;
        hitbox = new Rectangle(position.getX(), position.getY() + 6, cost14, cost10);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public Well(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                SoundImpl.POTION.play(false);
                Game.GAME.setLevel(LevelImpl.Level.PIT);

            }
        }
    }
}
