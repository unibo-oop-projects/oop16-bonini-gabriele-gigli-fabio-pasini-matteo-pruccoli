package graphics;

import util.Vector2;

public interface Spritesheet {

	int[] getPixels();

	SpriteImpl[] getSprites();

	Vector2<Integer> getDimension();

}