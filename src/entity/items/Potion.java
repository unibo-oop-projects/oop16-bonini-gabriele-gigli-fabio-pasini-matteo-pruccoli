package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Potion extends ItemImpl {

    public Potion(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.POTION;
        hitbox = new Rectangle(position.getX(), position.getY(), 8, 8);
    }

    public Potion(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                if (level.getPlayer().getHealth() + 30 >= level.getPlayer().getMaxHealth()) {
                    level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                } else {
                    level.getPlayer().setHealth(level.getPlayer().getHealth() + 30);
                }
                setRemove();
                SoundImpl.POTION.play(false);
            }
        }
    }
}