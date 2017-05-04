package graphics;

import util.Vector2;

public class AnimatedSprite extends SpriteImpl {

    private int frame = 0;
    private SpriteImpl sprite;
    private int rate;
    private int time = 0;
    private int length;
    private int count;

    public AnimatedSprite(final Vector2<Integer> dimension,final int length,final int rate,final SpriteSheet sheet) {
        super(dimension);
        this.sheet=sheet;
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

    public SpriteImpl getSprite() {
        return sprite;
    }
    
    public int getCount() {
        return count;
    }
    public void resetCount() {
        count=0;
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
