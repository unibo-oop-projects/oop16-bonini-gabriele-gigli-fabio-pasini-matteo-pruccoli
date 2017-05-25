package entity.items;

import java.awt.Dimension;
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
        setSprite(SpriteImpl.LADDER);
        setDimension(new Dimension(16,8));
        setRenderOffset(new Vector2Impl<Integer>(0,(int) getSprite().getDimension().getHeight() + TileImpl.TILE_SIZE - 2));
        setHitbox(new Rectangle(position.getX(), position.getY(), 16, 8));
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
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                Game.getGame().setLevel(LevelImpl.Level.MAIN, false);
            }
        }

    }

    @Override
    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(getPosition().getX()-getRenderOffset().getX(),
                        getPosition().getY() - getRenderOffset().getY()),
                        this.getSprite(), 1.0, false, false);
    }
}