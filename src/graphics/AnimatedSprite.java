package graphics;
/**
 * Implementazione della classe estesa AnimatedSprite
 *
 */
public class AnimatedSprite extends SpriteImpl implements Sprite {

    private int frame = 0;
    private Sprite sprite;
    private int rate;
    private int length;
	//time e contatore
	

    public AnimatedSprite(SpriteSheet sheet, int width, int height, int length, int rate) {
        super(sheet, width, height);
        this.length = length;
        this.rate = rate;
        sprite = sheet.getSprites()[0];
    }

   //.......
   
   
}
