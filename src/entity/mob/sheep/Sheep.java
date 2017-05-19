package entity.mob.sheep;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.Random;

import entity.mob.MobImpl;
import game.Game;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteSheetImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Sheep extends MobImpl {
    private Random random = new Random();
    private final int beeeee = 600;
    private int beUpdate = 0;
    private double distance;

    private enum Animation {
        DOWN, UP, LEFT, RIGHT;
    }

    public Sheep(final Vector2<Integer> position) {
        super(position, false);
        // 1 tipo di animazione es(moving)
        // dimensione tipi di animazione
        // 5 ogni quanto modifico la sprita in movimento
        getAnimations().add(AnimatedSprite.createAnimation(1, new Dimension[] { new Dimension(1, 3) }, new int[] { 5 },
                SpriteSheetImpl.SHEEP));
        setHitbox(new Rectangle(position.getX(), position.getY(), 8, 8));
        setAnimation(getAnimations().get(getSkin()).get(Animation.DOWN.ordinal()));
        setSprite((getAnimation().getSprite()));
        setRenderXOffset((int) getSprite().getDimension().getWidth() / 4);
    }

    public Sheep(int levelColor, String name) {
        super(levelColor, name);
    }

    @Override
    public void update() {
        if (!Game.getGame().isEditor()) {
            if (getWalking()) {
                getAnimation().update();
            } else {
                getAnimation().setFrame(0);
            }
            super.randomMove();
            super.update();
            if (getMovement().getX() != 0 || getMovement().getY() != 0) {
                move(getMovement(), false);
                getMovement().set(0, 0);
                setWalking(true);
            } else if ((getTime() & 1) == 0) {
                setWalking(false);
            }
            distance = Vector2Impl.getDistance(getPosition(), getLevel().getPlayer().getPosition());
            if (random.nextInt(beeeee) < 15 && beUpdate <= 0 && distance < 100) {
                SoundImpl.SHEEP.play(false);
                beUpdate = 520;
            }
            if (beUpdate > 0) {
                beUpdate--;
            }
        }
    }

    @Override
    public Sprite getAnimationSprite() {
        return getAnimation().getSprite();
    }

}
