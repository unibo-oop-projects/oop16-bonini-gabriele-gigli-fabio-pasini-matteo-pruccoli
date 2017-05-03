package graphics;

import util.Vector2;

public interface SpriteSheet {

	int[] getPixels();

	SpriteImpl[] getSprites();

	Vector2<Integer> getDimension();

}