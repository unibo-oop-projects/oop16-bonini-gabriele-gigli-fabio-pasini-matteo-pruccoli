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
        setSprite(SpriteImpl.HOUSE);
        setHitbox(new Rectangle(position.getX() + 2, position.getY() + 9, 32, 31));
        doorHitbox = new Rectangle(position.getX() + 17, position.getY() + 26, 2, 16);
    }

    public House(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (getLevel().getPlayer().getHitbox().intersects(doorHitbox)
                    && getLevel().getPlayer().getLastMovement().getY() < 0) {
                Game.GAME.setLevel(LevelImpl.Level.HOUSE);
            }
        }

    }

    public void render() {
        ScreenImpl.getScreen().render(new Vector2Impl<Integer>(getPosition().getX(), getPosition().getY()),
                this.getSprite(), 1.0, false, false);
    }

}
