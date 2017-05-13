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
        return new MenuImpl(frame, Option.AVVIO, Option.DIFFICOLTA, Option.COMANDO, Option.RIPRISTINA,
                Option.STATISTICHE);
    }

    @Override
    public MenuImpl menuImpostazioni(final JFrame frame) {
        return new MenuImpl(frame, Option.RIPRISTINA, Option.AVVIO);
    }

}
