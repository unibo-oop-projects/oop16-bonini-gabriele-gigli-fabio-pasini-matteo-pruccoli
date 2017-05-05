package menu.menu;

import javax.swing.JFrame;

/**
 * Implementazione interfaccia MenuBuilder.
 *
 */
public class MenuBuilderImpl implements MenuBuilder {

    @Override
    public MenuImpl menuAvvio(final JFrame frame) {
        // TODO Auto-generated method stub
        return new MenuImpl(frame, Opzioni.AVVIO, Opzioni.DIFFICOLTA, Opzioni.COMANDO, Opzioni.RIPRISTINA,
                Opzioni.STATISTICHE);
    }

    @Override
    public MenuImpl menuImpostazioni(final JFrame frame) {
        return new MenuImpl(frame, Opzioni.RIPRISTINA, Opzioni.AVVIO);
    }

}
