package graphics;

import util.Vector2;
import util.Vector2Impl;

public class Font {

	private static String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789.,!?'\"-+=/\\%()<>:;";

	public static void render(final String msg, final Vector2<Integer> position, final int color) {
		String m = msg.toUpperCase();

		for (int i = 0; i < m.length(); i++) {
			int charIndex = chars.indexOf(m.charAt(i));
			if (charIndex >= 0)
				ScreenImpl.getScreen().renderFont(new Vector2Impl<Integer>(position.getX() + (i * 8), position.getY()), SpriteImpl.spriteFromSpritesheet(new Vector2Impl<Integer>(8, 8), new Vector2Impl<Integer>(charIndex, 0), SpriteSheetImpl.FONT), color);
		}
	}

}
