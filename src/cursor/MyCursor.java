package cursor;
import java.awt.Cursor;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.net.URL;

import javax.swing.ImageIcon;

import editor.EditorImpl;

public class MyCursor {

    private Cursor c;
    private Toolkit toolkit = Toolkit.getDefaultToolkit();
    
    public MyCursor(final String path) {
        try {

            Image image = Toolkit.getDefaultToolkit().getImage(MyCursor.class.getResource(path));
            c = toolkit.createCustomCursor(image , new Point(0, 0), "cursor");
        } catch (Exception e) {
            c = Cursor.getPredefinedCursor(1);
        }
    }
    
    public Cursor createCursor() {
        return c;
    }
}




