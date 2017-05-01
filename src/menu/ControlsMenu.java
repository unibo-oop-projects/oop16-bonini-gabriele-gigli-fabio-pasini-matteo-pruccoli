package menu;

import graphics.Font;
import graphics.ScreenImpl;
import util.Vector2Impl;

public class ControlsMenu extends Menu {

	private Menu parent;
	private int timer = 10;

	public ControlsMenu(final Menu parent) {
		this.parent = parent;
	}

	public void update() {
		timer--;
		if (input.isEnter() && timer <= 0) {
			game.setMenu(parent);
			timer = 10;
		}
	}

	public void render() {
		for (int i = 0; i < ScreenImpl.getScreen().getDimension().getX() * ScreenImpl.getScreen().getDimension().getY(); i++) {
			ScreenImpl.getScreen().setPixels(i, 0x000000);
		}
		Font.render("CONTROLS", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ("CONTROLS".length() / 2.0) * 8), 10), 0xffffff);
		Font.render("WASD TO MOVE", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ("WASD TO MOVE".length() / 2.0) * 8), ScreenImpl.getScreen().getDimension().getY() / 2), 0xffffff);
		Font.render("SPACE TO ATTACK", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ("SPACE TO ATTACK".length() / 2.0) * 8), ScreenImpl.getScreen().getDimension().getY() / 2 + 10), 0xffffff);
		Font.render("MOUSE TO AIM", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ("MOUSE TO AIM".length() / 2.0) * 8), ScreenImpl.getScreen().getDimension().getY() / 2 + 20), 0xffffff);
		Font.render("MOUSE SX TO SHOOT", new Vector2Impl<Integer>((int) (ScreenImpl.getScreen().getDimension().getX() / 2 - ("MOUSE SX TO SHOOT".length() / 2.0) * 8), ScreenImpl.getScreen().getDimension().getY() / 2 + 30), 0xffffff);
	}
}
