package entity.items;

import entity.EntityImpl;
import graphics.ScreenImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

public abstract class ItemImpl extends EntityImpl implements Item {

    public final String name;
    public final int levelColor;
    public boolean solid;

    public ItemImpl(final Vector2<Integer> position, final boolean solid) {
        super(position);
        name = null;
        levelColor = 0;
        this.solid = solid;
    }

    public ItemImpl(final int levelColor, final String name) {
        this.name = name;
        this.levelColor = levelColor;
    }

    public abstract void update();

    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX(),
                        position.getY() - (int) sprite.getDimension().getHeight() + TileImpl.TILE_SIZE), this.sprite,
                        1.0, false, false);
    }

    public boolean isSolid() {
        return solid;
    }

    public int getLevelColor() {
        return levelColor;
    }

    public String getName() {
        return name;
    }

}