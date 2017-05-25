package entity.items;

import java.awt.Dimension;
import java.awt.Rectangle;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

/** Classe astratta Chest. */
public abstract class Chest extends ItemImpl {
    private AnimatedSprite sprite;
    private boolean animationStarted;
    private boolean soundStarted;
    private final int lastframe = 3;
    private boolean opened = false;
    private static final int YHITB = 5;
    private final int cost16 = 16;
    private final int cost15 = 15;

    /**
     * costruttore per gioco.
     * 
     * @param position
     *            posizione di spawn
     */
    public Chest(final Vector2<Integer> position) {
        super(position, false);
    }

    /**
     * costruttore per editor e level.
     * 
     * @param levelColor
     *            colore di spawn
     * @param name
     *            nome dell'oggetto
     */
    public Chest(final int levelColor, final String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (getLevel().getPlayer() != null) {
            if (!opened) {

                if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == getLevel().getPlayer()) {
                    setSolid(true);
                    animationStarted = true;
                }
                if (animationStarted) {
                    if (!soundStarted) {
                        soundStarted = true;
                        SoundImpl.DOOR_OPEN.play(false);
                    }
                    sprite.update();

                    if (sprite.getCount() == 1) {
                        opened = true;
                        sprite.setFrame(lastframe);
                    }
                }
            }
        }
    }

    @Override
    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(getPosition().getX()-getRenderOffset().getX(),
                        getPosition().getY() - getRenderOffset().getY()), this.sprite.getSprite(),
                        1.0, false, false);
    }

    /**
     * Setta la sprite del chest.
     * 
     * @param sprite
     *            sprite
     */
    public void setSprite(final AnimatedSprite sprite) {
        this.sprite = sprite;
    }
    
    public AnimatedSprite getSprite(){
        return sprite;
    }

    /**
     * Ottiene booleano aperto o chiuso.
     * 
     * @return se è aperto oppure no
     */
    public boolean isOpened() {
        return opened;
    }

    /**
     * Setta se aperto.
     * 
     * @param opened
     *            booleano aperto si o no.
     */
    public void setOpened(final boolean opened) {
        this.opened = opened;
    }

}
