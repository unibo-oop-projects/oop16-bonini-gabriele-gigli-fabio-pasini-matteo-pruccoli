package menu.menu;
/**
 * Implementazione interfaccia MenuBuilder.
 *
 */
public class MenuBuilderImpl implements MenuBuilder {

    @Override
    public MenuImpl menuAvvio() {
        // TODO Auto-generated method stub
        return new MenuImpl(Opzioni.AVVIO, Opzioni.DIFFICOLTA, Opzioni.COMANDO, Opzioni.RIPRISTINA,
                Opzioni.STATISTICHE);
    }

    @Override
    public MenuImpl menuImpostazioni() {
        return new MenuImpl(Opzioni.RIPRISTINA, Opzioni.AVVIO);
    }

}
