package entity.items;

import java.awt.Dimension;

import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Porta con chiave necessaria.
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
        getDimension().setSize(2, 1);
        getOffset().set(new Vector2Impl<Integer>(0, 0));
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
                // Se collide con un y +4 ,ed è senza chiave, compare il font su
                // schermo.
                if (mobCollision(new Vector2Impl<Integer>(0, 4), false) == getLevel().getPlayer()) {
                    if (!getLevel().getPlayer().getGotKey()) {
                        getLevel().getPlayer().setHasnotKey(true);
                    }
                }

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
                        getLevel().getPlayer().setGotKey(false);
                    }
                }
            }
        }
    }

}
