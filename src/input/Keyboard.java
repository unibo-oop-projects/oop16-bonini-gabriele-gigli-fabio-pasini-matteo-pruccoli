package input;

import java.awt.event.KeyEvent;

public interface Keyboard {

	void update(KeyEvent e, boolean isPressed);

	void keyTyped(KeyEvent e);

	void keyPressed(KeyEvent e);

	void keyReleased(KeyEvent e);

	boolean isUp();

	boolean isDown();

	boolean isLeft();

	boolean isRight();

	boolean isSpace();

	boolean isEnter();

	void reset();

}