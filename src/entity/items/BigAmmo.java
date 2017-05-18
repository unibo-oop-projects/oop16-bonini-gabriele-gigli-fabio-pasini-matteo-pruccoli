package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * implementazione item munizioni grandi.
 */
public class BigAmmo extends ItemImpl {
    private static final int NORMALAMMO = 35;
    private static final int SUPERAMMO = 10;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public BigAmmo(final Vector2<Integer> position) {
        super(position, false);
        setSprite(SpriteImpl.BIGAMMOCHEST);
        setHitbox(new Rectangle(position.getX(), position.getY(), 16, 8));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public BigAmmo(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                getLevel().getPlayer().setAmmo(getLevel().getPlayer().getAmmo()[0] + NORMALAMMO,
                        getLevel().getPlayer().getAmmo()[1] + SUPERAMMO);
                setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}