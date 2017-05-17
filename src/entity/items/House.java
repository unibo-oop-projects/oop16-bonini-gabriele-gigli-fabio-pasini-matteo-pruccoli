package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.LevelImpl;
import util.Vector2;
import util.Vector2Impl;

public class House extends ItemImpl {
    private Rectangle doorHitbox;

    public House(Vector2<Integer> position) {
        super(position, true);
        sprite = SpriteImpl.HOUSE;
        hitbox = new Rectangle(position.getX() + 2, position.getY() + 9, 32, 31);
        doorHitbox = new Rectangle(position.getX() + 17, position.getY() + 26, 2, 16);
    }

    public House(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (level.getPlayer().getHitbox().intersects(doorHitbox)) {
                Game.GAME.setLevel(LevelImpl.Level.HOUSE);
            }
        }

    }

    public void render() {
        ScreenImpl.getScreen().render(new Vector2Impl<Integer>(position.getX(), position.getY()), this.sprite, 1.0,
                false, false);
    }

}
