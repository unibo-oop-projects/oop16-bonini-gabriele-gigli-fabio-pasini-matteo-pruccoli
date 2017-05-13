package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Potion extends ItemImpl {

    public Potion(final Vector2<Integer> position) {
        super(position, -1, null);
        sprite = SpriteImpl.POTION;
        hitbox=new Rectangle(position.getX(),position.getY(),8,8);
    }

    public Potion(final int levelColor, final String name) {
        super(new Vector2Impl<Integer>(0, 0), levelColor, name);
        sprite = SpriteImpl.POTION;
        hitbox=new Rectangle(position.getX(),position.getY(),8,8);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0,0), false)==level.getPlayer()) {
                level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                setRemove();
                SoundImpl.potion.play(false);
            }
        }
    }
}