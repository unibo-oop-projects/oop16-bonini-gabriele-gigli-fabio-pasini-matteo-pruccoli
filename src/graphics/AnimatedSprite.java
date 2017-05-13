package graphics;

import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;

import util.Vector2Impl;

public class AnimatedSprite extends SpriteImpl {

    private int frame = 0;
    private Sprite sprite;
    private int rate;
    private int time = 0;
    private int length;
    private int count;

    public AnimatedSprite(final Dimension dimension, final int length, final int rate, final SpriteSheet sheet) {
        super(dimension);
        this.sheet = sheet;
        this.length = length;
        this.rate = rate;
        sprite = sheet.getSprites()[0];
    }

    public void update() {
        time++;
        if (time % rate == 0) {
            if (frame >= length - 1) {
                count++;
                frame = 0;
            } else {
                frame++;
            }
            sprite = sheet.getSprites()[frame];
        }
    }

    public static List<AnimatedSprite> createAnimation(int animationTypeCount, Dimension[] dimensions, int[] rates,
            SpriteSheet sheet) {
        List<AnimatedSprite> animation = new ArrayList<>();
        for (int i = 0; i < animationTypeCount; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                animation.add(new AnimatedSprite(new Dimension(16, 16), (int) dimensions[i].getHeight(), rates[i],
                        new SpriteSheetImpl(sheet, new Vector2Impl<Integer>(i2, getAnimationIndex(i, dimensions)),
                                dimensions[i], new Dimension(16, 16))));
            }
        }
        return animation;
    }

    private static int getAnimationIndex(int index, Dimension[] dimensions) {
        int ind = 0;
        for (int i = 0; i < index; i++) {
            ind += dimensions[i].getHeight();
        }
        return ind;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public int getCount() {
        return count;
    }

    public void resetCount() {
        count = 0;
    }

    public void setFrameRate(final int frames) {
        rate = frames;
    }

    public int getFrame() {
        return frame;
    }

    public void setFrame(final int index) {
        sprite = sheet.getSprites()[index];
    }

    @Override
    public int[] getPixels() {
        return sprite.getPixels();
    }

}
