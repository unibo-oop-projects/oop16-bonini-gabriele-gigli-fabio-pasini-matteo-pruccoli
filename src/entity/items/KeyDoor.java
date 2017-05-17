package entity.items;

import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione porta.
 */
public class KeyDoor extends Door {

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public KeyDoor(final Vector2<Integer> position) {
        super(position);
        setSolid(true);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public KeyDoor(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (level.getPlayer().getGotKey()) {
                setSolid(false);
            }
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                setSolid(true);
                setAnimationStarted(true);
            }
            if (getAnimationStarted()) {
                getSprite().update();
                if (getSprite().getCount() == 1) {
                    setRemove();
                }
            }
        }
    }
}
