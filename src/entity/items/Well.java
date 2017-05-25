package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.LevelImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Pozzo.
 */
public class Well extends ItemImpl {
    private final int cost14 = 14;
    private final int cost10 = 10;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Well(final Vector2<Integer> position) {

        super(position, false);
        setSprite(SpriteImpl.WELL);
        setDimension(new Dimension(16,16));
        setRenderOffset(new Vector2Impl<Integer>(0,(int) getSprite().getDimension().getHeight() / 2));
        setHitbox(new Rectangle(position.getX(), position.getY() - 2, 14, 10));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public Well(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                Game.getGame().setLevel(LevelImpl.Level.PIT, false);
            }
        }
    }

    @Override
    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(getPosition().getX()-getRenderOffset().getX(),
                        getPosition().getY() - getRenderOffset().getY()), this.getSprite(), 1.0,
                        false, false);
    }
}
