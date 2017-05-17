package entity.items;

import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.LevelImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione scala a pioli.
 */
public class Ladder extends ItemImpl {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Ladder(final Vector2<Integer> position) {
        super(position, false);
        final int cost7 = 7;
        sprite = SpriteImpl.LADDER;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, cost7);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public Ladder(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (level.getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {
                Game.GAME.setLevel(LevelImpl.Level.MAIN);
            }
        }

    }

    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX(),
                        position.getY() - (int) sprite.getDimension().getHeight() + TileImpl.TILE_SIZE-2), this.sprite,
                        1.0, false, false);
    }
}
