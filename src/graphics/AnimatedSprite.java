package graphics;

/**
 * Implementazione della classe estesa AnimatedSprite
 *
 */
public class AnimatedSprite extends SpriteImpl {

    private int frame = 0;
    private SpriteImpl sprite;
    private int rate;
    private int time = 0;
    private int length;
    private int count;

    public AnimatedSprite(SpriteSheetImpl sheet, int width, int height, int length, int rate) {
        super(width, height);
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

    public SpriteImpl getSprite() {
        return sprite;
    }

    public int getCount() {
        return count;
    }

    public void resetCount() {
        count = 0;
    }

    public void setFrameRate(int frames) {
        rate = frames;
    }

    public int getFrame() {
        return frame;
    }

    public void setFrame(int index) {
        sprite = sheet.getSprites()[index];
    }
}
