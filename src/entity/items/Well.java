package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.SpriteImpl;
import level.LevelImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Well extends ItemImpl {

    public Well(final Vector2<Integer> position) {
        super(position, false);
        sprite = SpriteImpl.WELL;
        hitbox = new Rectangle(position.getX(), position.getY(), 14, 12);
    }

    public Well(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                SoundImpl.POTION.play(false);
                Game.GAME.setLevel(LevelImpl.Level.PIT);
            }
        }
    }
}
