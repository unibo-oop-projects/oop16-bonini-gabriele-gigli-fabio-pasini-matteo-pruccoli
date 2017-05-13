package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import util.Vector2;
import util.Vector2Impl;

public class Door extends ItemImpl {

    public Door(final Vector2<Integer> position) {
        super(position);
        sprite = SpriteImpl.DOOR;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, 16);
    }

    public Door(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                // boh

                // level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                // SE HAI LA CHIAVE setRemove();
                // SoundImpl.potion.play(false);
            }
        }
    }
}
