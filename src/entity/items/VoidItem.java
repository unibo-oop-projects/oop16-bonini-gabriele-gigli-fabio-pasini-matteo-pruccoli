package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import graphics.SpriteImpl;
import util.Vector2;

/** Classe Oggetto solo estetico. */
public class VoidItem extends ItemImpl {

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public VoidItem(final Vector2<Integer> position) {
        super(position, true);
        setSprite(SpriteImpl.BED);
        setDimension(new Dimension(16, 16));
        setHitbox(new Rectangle(position.getX(), position.getY(), 16,
                16));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public VoidItem(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
    }
}