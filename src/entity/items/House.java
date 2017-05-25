package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.LevelImpl;
import sound.SoundImpl;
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
        final int cost62 = 62;
        final int cost58 = 58;
        final int cost19 = 19;
        final int cost70 = 70;
        final int cost65 = 65;
        setDimension(new Dimension(cost70, cost65));
        setSprite(SpriteImpl.HOUSE);
        setRenderOffset(new Vector2Impl<Integer>((int) getSprite().getDimension().getWidth() / 2,
                (int) getSprite().getDimension().getHeight() / 2));
        setHitbox(new Rectangle(position.getX() - getRenderOffset().getX() + 1,
                position.getY() - getRenderOffset().getY() + cost9, cost62, cost58));
        doorHitbox = new Rectangle(position.getX() - 1, position.getY() + cost19, 2, 16);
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
                SoundImpl.DOOR_OPEN.play(false);
                Game.getGame().setLevel(LevelImpl.Level.HOUSE, false);
            }
        }

    }

    @Override
    public void render() {
        ScreenImpl.getScreen().render(new Vector2Impl<Integer>(getPosition().getX() - getRenderOffset().getX(),
                getPosition().getY() - getRenderOffset().getY()), this.getSprite(), 1.0, false, false);
    }

}
