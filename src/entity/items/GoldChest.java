package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.SpriteSheetImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione Gold chest.
 */
public class GoldChest extends ItemImpl {
    private AnimatedSprite sprite;
    private boolean animationStarted;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public GoldChest(final Vector2<Integer> position) {
        super(position, false);
        final int cost15 = 15;
        sprite = new AnimatedSprite(new Dimension(16, 16), 4, 8, SpriteSheetImpl.CHESTSET);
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
        if (getLevel().getPlayer() != null) {
            if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                setSolid(true);
                animationStarted = true;
            }
            if (animationStarted) {
                sprite.update();
                if (sprite.getCount() == 1) {
                    setRemove();
                }
            }
        }
    }

    @Override
    public void render() {
        ScreenImpl.getScreen().render(new Vector2Impl<Integer>(getPosition().getX(), getPosition().getY()),
                this.sprite.getSprite(), 1.0, false, false);
    }
}
