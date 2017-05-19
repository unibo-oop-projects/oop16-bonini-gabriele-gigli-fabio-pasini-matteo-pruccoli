package cursor;
import java.awt.Cursor;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;

public class MyCursor {

    private Cursor c;
    private Toolkit toolkit = Toolkit.getDefaultToolkit();
    
    public MyCursor(final String path) {
        try {
            Image image = toolkit.getImage(path);
            c = toolkit.createCustomCursor(image , new Point(0, 0), "img");
        } catch (Exception e) {
            c = Cursor.getPredefinedCursor(1);
        }
    }
    
    public Cursor createCursor() {
        return c;
    }
}




