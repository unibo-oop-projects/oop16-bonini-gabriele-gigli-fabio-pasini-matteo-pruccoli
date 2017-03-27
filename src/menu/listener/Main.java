package listener;

import java.awt.Dimension;

import javax.swing.JFrame;

import menu.MenuBuilderImpl;
import menu.MenuImpl;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        MenuImpl menu = (MenuImpl) new MenuBuilderImpl().menuAvvio();
        //MenuImpl menu = new MenuImpl(Opzioni.AVVIO);
        JFrame frame = new JFrame();
        frame.addKeyListener(new InputListener(menu));
        frame.getContentPane().add(menu);
        frame.setSize(new Dimension(500, 500));
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
