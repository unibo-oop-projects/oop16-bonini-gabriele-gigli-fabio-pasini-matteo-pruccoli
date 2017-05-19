package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import level.LevelImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione porta.
 */
public class HouseDoor extends Door {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public HouseDoor(final Vector2<Integer> position) {
        super(position);
        final int cost7 = 7;
        setHitbox(new Rectangle(position.getX(), position.getY() + 2, 16, cost7));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public HouseDoor(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                setSolid(true);
                setAnimationStarted(true);
            }
            if (getAnimationStarted()) {
                getSprite().update();
                if (getSprite().getCount() == 1) {
                    setRemove();
                    Game.GAME.setLevel(LevelImpl.Level.MAIN);
                }
            }
        }

    }
}
