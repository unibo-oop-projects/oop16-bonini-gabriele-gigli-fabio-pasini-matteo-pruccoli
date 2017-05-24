package entity.items;

import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione porta.
 */
public class KeyDoor extends Door {

    private final int lastframe = 3;
    private boolean opened = false;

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
        if (getLevel().getPlayer() != null) {
            if (!opened) {
                if (getLevel().getPlayer().getGotKey()) {
                    setSolid(false);
                }
                if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                    setSolid(true);
                    setAnimationStarted(true);
                }
                if (getAnimationStarted()) {
                    if (!isSoundStarted()) {
                        setSoundStarted(true);
                        SoundImpl.DOOR_OPEN.play(false);
                    }
                    getSprite().update();
                    if (getSprite().getCount() == 1) {
                        opened = true;
                        setSolid(false);
                        getSprite().setFrame(lastframe);
                    }
                }
            }
        }
    }
}
