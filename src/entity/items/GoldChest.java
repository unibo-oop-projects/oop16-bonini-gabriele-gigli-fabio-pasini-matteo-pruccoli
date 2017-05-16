package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class GoldChest extends ItemImpl {

    public GoldChest(final Vector2<Integer> position) {
        super(position,false);
        sprite = SpriteImpl.CHEST;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, 8);
    }

    public GoldChest(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                // boh WIN THE GAME
            	SpriteImpl.CHEST.update();
                
                //Compare un font che dice :  +20 normal + 10 super
                //Dopo un timer viene rimosso
                //setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}
