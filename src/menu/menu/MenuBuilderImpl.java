package menu.menu;

/**
 * Implementazione interfaccia MenuBuilder.
 *
 */
public class MenuBuilderImpl implements MenuBuilder {

    @Override
    public MenuImpl startMenu() {
        // TODO Auto-generated method stub
        return new MenuImpl(Option.START, Option.DIFF, Option.COMMAND,
                Option.STATS, Option.EDITOR);
    }

    @Override
    public MenuImpl stettingsMenu() {
        return new MenuImpl(Option.START, Option.COMMAND, Option.STATS);
    }

}
