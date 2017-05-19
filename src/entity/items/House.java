package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.LevelImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione casa.
 */
public class House extends ItemImpl {
    private Rectangle doorHitbox;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public House(final Vector2<Integer> position) {
        super(position, true);
        final int cost9 = 9;
        final int cost32 = 32;
        final int cost31 = 31;
        final int cost17 = 17;
        final int cost26 = 26;
        setSprite(SpriteImpl.HOUSE);
        setHitbox(new Rectangle(position.getX() + 2, position.getY() + cost9, cost32, cost31));
        doorHitbox = new Rectangle(position.getX() + cost17, position.getY() + cost26, 2, 16);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public House(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (getLevel().getPlayer().getHitbox().intersects(doorHitbox)
                    && getLevel().getPlayer().getLastMovement().getY() < 0) {
                Game.getGame().setLevel(LevelImpl.Level.HOUSE);
            }
        }

    }

    @Override
    public void render() {
        ScreenImpl.getScreen().render(new Vector2Impl<Integer>(getPosition().getX(), getPosition().getY()),
                this.getSprite(), 1.0, false, false);
    }

}
