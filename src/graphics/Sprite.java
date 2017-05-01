package graphics;

import util.Vector2;

public interface Sprite {

	int[] getPixels();

	void setPixels(int[] pixels);

	Vector2<Integer> getDimension();

}