package menu;

import game.Game;
import graphics.Font;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import util.Vector2Impl;

public class TitleMenu extends Menu {

	String[] options = { "Play", "Controls", "Create level" };
	private int selected = 0;
	private int timer;

	public void update() {
		timer--;
		if (input.isDown() && selected < options.length - 1 && timer <= 0) {
			selected++;
			timer = 10;
		}
		if (input.isUp() && selected > 0 && timer <= 0) {
			selected--;
			timer = 10;
		}
		if (input.isEnter() && timer <= 0) {
			if (selected == 0) {
				game.setMenu(null);
			} else if (selected == 1) {
				game.setMenu(new ControlsMenu(this));
				timer = 10;
			} else {
				Game.setEnable(false);
				timer = 10;
			}
		}
	}

	public void render() {
		for (int i = 0; i < ScreenImpl.getScreen().getDimension().getX() * ScreenImpl.getScreen().getDimension().getY(); i++) {
			ScreenImpl.getScreen().setPixels(i, 0x000000);
		}
		ScreenImpl.getScreen().render(new Vector2Impl<Integer>(15, 20), SpriteImpl.LOGO, 0.0, false);
		if (selected == 0)
			Font.render(">", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[0].length() / 2.0) * 8) - 10), ScreenImpl.getScreen().getDimension().getY() / 2 + 10), 0xffffff);

		Font.render(options[0], new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[0].length() / 2.0) * 8)), ScreenImpl.getScreen().getDimension().getY() / 2 + 10), 0xffffff);

		if (selected == 0)
			Font.render("<", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 + ((options[0].length() / 2.0) * 8)), ScreenImpl.getScreen().getDimension().getY() / 2 + 10), 0xffffff);

		if (selected == 1)
			Font.render(">", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[1].length() / 2.0) * 8) - 10), ScreenImpl.getScreen().getDimension().getY() / 2 + 22), 0xffffff);

		Font.render(options[1], new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[1].length() / 2.0) * 8)), ScreenImpl.getScreen().getDimension().getY() / 2 + 22), 0xffffff);

		if (selected == 1)
			Font.render("<", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 + ((options[1].length() / 2.0) * 8) + 2), ScreenImpl.getScreen().getDimension().getY() / 2 + 22), 0xffffff);
		if (selected == 2)
			Font.render(">", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[2].length() / 2.0) * 8) - 10), ScreenImpl.getScreen().getDimension().getY() / 2 + 34), 0xffffff);

		Font.render(options[2], new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ((options[2].length() / 2.0) * 8)), ScreenImpl.getScreen().getDimension().getY() / 2 + 34), 0xffffff);

		if (selected == 2)
			Font.render("<", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 + ((options[2].length() / 2.0) * 8) + 2), ScreenImpl.getScreen().getDimension().getY() / 2 + 34), 0xffffff);
	}
}