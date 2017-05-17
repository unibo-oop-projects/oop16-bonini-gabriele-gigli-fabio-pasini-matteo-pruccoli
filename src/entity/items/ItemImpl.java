package entity.items;

import entity.EntityImpl;
import graphics.ScreenImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * implementazione di un item generico.
 */
public abstract class ItemImpl extends EntityImpl implements Items {

    private final String name;
    private final int levelColor;
    private boolean solid;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     * @param solid
     *            se è solido
     */
    public ItemImpl(final Vector2<Integer> position, final boolean solid) {
        super(position);
        name = null;
        levelColor = 0;
        this.solid = solid;
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public ItemImpl(final int levelColor, final String name) {
        this.name = name;
        this.levelColor = levelColor;
    }

    @Override
    public abstract void update();

    @Override
    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX(),
                        position.getY() - (int) sprite.getDimension().getHeight() + TileImpl.TILE_SIZE), this.sprite,
                        1.0, false, false);
    }

    @Override
    public boolean isSolid() {
        return solid;
    }

    @Override
    public int getLevelColor() {
        return levelColor;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * @param sol
     *            setta se è solido
     */
    public void setSolid(final boolean sol) {
        solid = sol;
    }

}