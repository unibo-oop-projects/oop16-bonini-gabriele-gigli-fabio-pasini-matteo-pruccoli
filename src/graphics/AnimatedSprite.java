package graphics;
/**
 * Implementazione della classe estesa AnimatedSprite
 *
 */
public class AnimatedSprite extends SpriteImpl implements Sprite {

    private int frame = 0;
    private Sprite sprite;
    private int rate;
    private int time = 0;
    private int length;
    private int count;
	

    public AnimatedSprite(SpriteSheet sheet, int width, int height, int length, int rate) {
        super(sheet, width, height);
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

    public Sprite getSprite() {
        return sprite;
    }
   
   
}
