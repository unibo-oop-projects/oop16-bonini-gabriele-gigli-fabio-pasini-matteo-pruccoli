package entity.items;

import java.awt.Rectangle;

import graphics.Sprite;
import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/** Classe Oggetto solo estetico. */
public class VoidItem extends ItemImpl {
    private Sprite sprite1;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public VoidItem(final Vector2<Integer> position) {
        super(position, false);
        setSprite(SpriteImpl.BED);
        setHitbox(new Rectangle(position.getX(), position.getY(), 16, 16));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     * @param sprite
     *            sprite dell'oggetto
     */
    public VoidItem(final int levelColor, final String name, final Sprite sprite) {
        super(levelColor, name);
        this.sprite1 = sprite;
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                setSolid(true);
                SoundImpl.POTION.play(false);
            }
        }
    }
}