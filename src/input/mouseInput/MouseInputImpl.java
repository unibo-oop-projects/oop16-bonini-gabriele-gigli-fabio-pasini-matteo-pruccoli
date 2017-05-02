package input.mouseInput;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseInputImpl implements MouseInput, MouseListener, MouseMotionListener{

  private int mouseX;
  private int mouseY;
  private int mouseB;

  public MouseInputImpl() {
    this.mouseX = -1;
    this.mouseY = -1;
    this.mouseB = 0;
  }
  @Override
  public void mouseClicked(final MouseEvent e) {
    mouseB = e.getButton();
  }

  @Override
  public void mouseEntered(final MouseEvent e) {
    // TODO Auto-generated method stub

  }

  @Override
  public void mouseExited(final MouseEvent e) {
    // TODO Auto-generated method stub

  }

  @Override
  public void mousePressed(final MouseEvent e) {
    // TODO Auto-generated method stub

  }

  @Override
  public void mouseReleased(final MouseEvent e) {
    mouseB = 0;
  }

  /* mouse motion listener */
  @Override
  public void mouseDragged(final MouseEvent e) {
    mouseX = e.getX();
    mouseY = e.getY();
  }

  @Override
  public void mouseMoved(final MouseEvent e) {
    mouseX = e.getX();
    mouseY = e.getY();
  }

  public int getY() {
    return this.mouseY;
  }

  public int getX() {
    return this.mouseX;
  }

  public int getClickedButton() {
    return this.mouseB;
  }
}
