package menu.menu;

/**
 * Implementazione interfaccia MenuBuilder.
 *
 */
public class MenuBuilderImpl implements MenuBuilder {

    @Override
    public MenuImpl startMenu() {
        // TODO Auto-generated method stub
        return new MenuImpl(Option.START, Option.COMMAND,
                Option.STATS, Option.EDITOR, Option.DIFF);
    }

    @Override
    public MenuImpl settingsMenu() {
        return new MenuImpl(Option.START, Option.COMMAND, Option.STATS);
    }

}
