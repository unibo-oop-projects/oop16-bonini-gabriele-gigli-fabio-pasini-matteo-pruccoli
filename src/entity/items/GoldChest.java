package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import game.Game;
import graphics.AnimatedSprite;
import graphics.SpriteSheetImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Gold chest.
 */
public class GoldChest extends Chest {
    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public GoldChest(final Vector2<Integer> position) {
        super(position);
        setSprite(new AnimatedSprite(new Dimension(16, 16), 4, 8, SpriteSheetImpl.GOLDCHESTSET));
        setDimension(new Dimension(16, 16));
        setRenderOffset(new Vector2Impl<Integer>(0, (int) getSprite().getDimension().getHeight() / 2));
        setHitbox(new Rectangle(position.getX(), position.getY(), 16, 16));
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public GoldChest(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {

        super.update();
        if (isOpened()) {
            if (!Game.getGame().getGamewin()) {
                Game.getGame().setGameWin(true);
            }
        }

    }

}
