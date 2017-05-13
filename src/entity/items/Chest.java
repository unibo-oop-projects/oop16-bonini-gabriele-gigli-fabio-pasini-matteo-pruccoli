package entity.items;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Chest extends ItemImpl {

    public Chest(final Vector2<Integer> position) {
        super(position, -1, null);
        sprite = SpriteImpl.CHEST;
    }

    public Chest(final int levelColor, final String name) {
        super(new Vector2Impl<Integer>(0, 0), levelColor, name);
        sprite = SpriteImpl.CHEST;
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (level.getPlayer().getPosition().getX() > position.getX() - 8
                    && level.getPlayer().getPosition().getX() < position.getX() + 8
                    && level.getPlayer().getPosition().getY() > position.getY() - 8
                    && level.getPlayer().getPosition().getY() < position.getY() + 8) {
                // boh

                // level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                setRemove();
                // SoundImpl.potion.play(false);
            }
        }
    }
}
