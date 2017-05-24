package cursor;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

/**
 * Classe MyCurson.
 */
public class MyCursor {

    private Cursor c;
    private Toolkit toolkit = Toolkit.getDefaultToolkit();
    public static Cursor SNIPER = new MyCursor("/cursors/mirino.png").createCursor();

    public static Cursor SWORD_T_DX = new MyCursor(CURSOR.CURSORS_SWORD_T_DX.getPath()).createCursor();
    public static Cursor SWORD_B_DX = new MyCursor(CURSOR.CURSORS_SWORD_B_DX.getPath()).createCursor();
    public static Cursor SWORD_B_SX = new MyCursor(CURSOR.CURSORS_SWORD_B_SX.getPath()).createCursor();
    public static Cursor SWORD_T_SX = new MyCursor(CURSOR.CURSORS_SWORD_T_SX.getPath()).createCursor();

    /**
     * Costruttore.
     * 
     * @param path
     *            percorso relativo dell'immagine da caricare
     */
    private MyCursor(final String path) {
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
    private Cursor createCursor() {
        return c;
    }
}
