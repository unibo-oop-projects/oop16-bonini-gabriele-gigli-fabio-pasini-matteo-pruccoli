package entity.items;

import java.awt.Rectangle;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class BigAmmo extends ItemImpl {
    private static final int normalAmmo = 35;
    private static final int superAmmo = 10;

    
    
    public BigAmmo(final Vector2<Integer> position) {
        super(position,false);
        sprite = SpriteImpl.BIGAMMOCHEST;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, 8);
    }

    public BigAmmo(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                level.getPlayer().setAmmo(level.getPlayer().getAmmo()[0] + normalAmmo, level.getPlayer().getAmmo()[1] + superAmmo);
                setRemove();
                SoundImpl.potion.play(false);
            }
        }
    }
}