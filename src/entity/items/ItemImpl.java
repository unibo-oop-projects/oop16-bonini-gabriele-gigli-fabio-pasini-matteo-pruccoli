package entity.items;

import entity.EntityImpl;
import graphics.ScreenImpl;
import util.Vector2;

public abstract class ItemImpl extends EntityImpl implements Item {

    public final String name;
    public final int levelColor;

    public ItemImpl(final Vector2<Integer> position) {
        super(position);
        name = null;
        levelColor = 0;
    }
    
    public ItemImpl(final int levelColor, final String name) {
        this.name = name;
        this.levelColor = levelColor;
    }

    public abstract void update();

    public void render() {
        ScreenImpl.getScreen().render(position, this.sprite, 1.0, false);
    }

}