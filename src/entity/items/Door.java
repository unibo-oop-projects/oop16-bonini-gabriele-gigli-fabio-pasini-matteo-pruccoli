package entity.items;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Door extends ItemImpl {

    public Door(final Vector2<Integer> position) {
        super(position, -1, null);
        sprite = SpriteImpl.DOOR;
    }

    public Door(final int levelColor, final String name) {
        super(new Vector2Impl<Integer>(0, 0), levelColor, name);
        sprite = SpriteImpl.DOOR;
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (level.getPlayer().getPosition().getX() > position.getX() - 16
                    && level.getPlayer().getPosition().getX() < position.getX() + 16
                    && level.getPlayer().getPosition().getY() > position.getY() - 16
                    && level.getPlayer().getPosition().getY() < position.getY() + 16) {
                // boh

                // level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                //SE HAI LA CHIAVE setRemove();
                // SoundImpl.potion.play(false);
            }
        }
    }
}
