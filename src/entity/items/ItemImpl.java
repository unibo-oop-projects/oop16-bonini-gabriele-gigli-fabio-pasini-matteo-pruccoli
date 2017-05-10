package entity.items;

import entity.EntityImpl;
import graphics.ScreenImpl;
import util.Vector2;

public abstract class ItemImpl extends EntityImpl implements Item {

    public final String name;
    public final int levelColor;

    public static final ItemImpl[] ITEMS = new ItemImpl[] { new Potion(0xFF7FEEFF, "Potion"), new Helm(0xFFC0C0C0, "Helm") };
   //ho aggiunto helm
    
    
    public ItemImpl(final Vector2<Integer> position,final int levelColor,final String name) {
        super(position);
        this.name = name;
        this.levelColor = levelColor;
    }

    public abstract void update();

    public void render() {
        ScreenImpl.getScreen().render(position, this.sprite, 1.0, false);
    }

}