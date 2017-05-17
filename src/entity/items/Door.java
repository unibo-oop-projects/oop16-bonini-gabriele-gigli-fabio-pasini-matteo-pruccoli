package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.SpriteSheetImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

/**
 * Implementazione porta.
 */
public abstract class Door extends ItemImpl {

    private AnimatedSprite sprite;
    private boolean animationStarted;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Door(final Vector2<Integer> position) {
        super(position, false);
        final int cost7 = 7;
        sprite = new AnimatedSprite(new Dimension(16, 24), 4, 8, SpriteSheetImpl.DOORSET);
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
    public Door(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {

    }

    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX(),
                        position.getY() - (int) sprite.getDimension().getHeight() + TileImpl.TILE_SIZE), this.sprite,
                        1.0, false, false);
    }

@Override
    public AnimatedSprite getSprite() {
        return sprite;
    }

    /**
     * @return
     */
    public boolean getAnimationStarted() {
        return animationStarted;
    }

    /**
     * @param animationStarted
     */
    public void setAnimationStarted(final boolean animationStarted) {
        this.animationStarted = animationStarted;
    }
}
