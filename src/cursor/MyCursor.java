package cursor;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

/**
 *
 */
public class MyCursor {

    private Cursor c;
    private Toolkit toolkit = Toolkit.getDefaultToolkit();

    /**
     * Costruttore.
     * 
     * @param path
     *            percorso relativo dell'immagine da caricare
     */
    public MyCursor(final String path) {
        try {
            BufferedImage image = ImageIO.read(MyCursor.class.getResource(path));
            c = toolkit.createCustomCursor(image, new Point(image.getWidth() / 2, image.getHeight() / 2), "cursor");
        } catch (Exception e) {
            c = Cursor.getPredefinedCursor(1);
        }
    }

    /**
     * ritorna il cursore relativo al percorso specificato nel costruttore.
     * 
     * @return ritorna il cursore creato
     */
    public Cursor createCursor() {
        return c;
    }
}
