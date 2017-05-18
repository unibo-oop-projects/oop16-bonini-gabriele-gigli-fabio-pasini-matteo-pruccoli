package entity.mob.sheep;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.Random;

import entity.mob.MobImpl;
import entity.mob.MobImpl.Direction;
import graphics.AnimatedSprite;
import graphics.Sprite;
import graphics.SpriteSheetImpl;
import util.Vector2;
import util.Vector2Impl;

public class Sheep extends MobImpl{
    private int n;
    private Random random = new Random();
    
    private enum Animation {
        DOWN, UP, LEFT, RIGHT;
    }
    
    public Sheep (final Vector2<Integer> position) {
        super(position, false);
        //1 tipo di animazione es(moving)
        //dimensione tipi di animazione
        //5 ogni quanto modifico la sprita in movimento
        getAnimations().add(AnimatedSprite.createAnimation(1,
            new Dimension[] { new Dimension(1, 1)}, new int[] { 5 }, SpriteSheetImpl.SHEEP));
        setHitbox(new Rectangle(position.getX(), position.getY(), 8, 8));
        setAnimation(getAnimations().get(getSkin()).get(Animation.DOWN.ordinal()));
        setSprite ( (getAnimation().getSprite()));
    }
    public Sheep(int levelColor, String name) {
        super(levelColor, name);
        
    }

    @Override
    public void update() {
        if (getWalking()) {
            getAnimation().update();
        } else {
            getAnimation().setFrame(0);
        }
        if (getTime() % 60 == 0) {
            
            n = random.nextInt(6);
        }
        if (n <= 3) {
            if (n == 0 && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, 1))).isSolid()
                    && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, 1))).isSwimmable()) {
                setAnimation(getAnimations().get(getSkin()).get(Animation.DOWN.ordinal()));
                getMovement().setY(getMovement().getX() + (1));
            }
            if (n == 1 && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, -1))).isSolid()
                    && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(0, -1)))
                            .isSwimmable()) {
                setAnimation(getAnimations().get(getSkin()).get(Animation.UP.ordinal()));
                getMovement().setY(getMovement().getX() - (1));
            }
            if (n == 2 && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(1, 0))).isSolid()
                    && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(1, 0))).isSwimmable()) {
                setAnimation(getAnimations().get(getSkin()).get(Animation.RIGHT.ordinal()));
                getMovement().setX(getMovement().getX() + (1));
            }
            if (n == 3 && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(-1, 0))).isSolid()
                    && !getLevel().getTile(tileCoordinate(getPosition(), new Vector2Impl<Integer>(-1, 0)))
                            .isSwimmable()) {
                setAnimation(getAnimations().get(getSkin()).get(Animation.LEFT.ordinal()));
                getMovement().setX(getMovement().getX() - (1));
            }
        }

        
        super.update();
        if (getMovement().getX() != 0 || getMovement().getY() != 0) {
            move(getMovement(), false);
            getMovement().set(0, 0);
            setWalking(true);
        }
    }
    @Override
    public Sprite getAnimationSprite() {
        return getAnimation().getSprite();
    }

}
