package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import game.Game;
import graphics.AnimatedSprite;
import graphics.SpriteSheetImpl;
import util.Vector2;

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
        final int cost15 = 15;
        setSprite(new AnimatedSprite(new Dimension(16, 16), 4, 8, SpriteSheetImpl.GOLDCHESTSET));
        setHitbox(new Rectangle(position.getX(), position.getY() + 3, 16, cost15));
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
            Game.getGame().setGameWin(true);

        }

    }

}
