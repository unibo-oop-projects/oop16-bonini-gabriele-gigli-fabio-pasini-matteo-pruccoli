package menu.menu;

import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import menu.guifactory.GUIFactoryMenuImpl;
import menu.listener.InputListener;

/**
 * Implementazione dell'interfaccia Menu, crea un oggetto menu con i comandi
 * speificati per parametro.
 */
public class MenuImpl extends JPanel implements Menu {

    private ArrayList<JLabel> optionLabel = new ArrayList<>();
    private ArrayList<Option> optionEnum = new ArrayList<>();
    private JFrame frame;
    private InputListener listener;
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private final GUIFactoryMenuImpl menuFactory = new GUIFactoryMenuImpl();

    /**
     * @param arg
     *            comandi da assegnare allo specifico menu
     */
    public MenuImpl(final JFrame frame, final Option... arg) {
        for (Option x : arg) {
            optionLabel.add(menuFactory.createLabel(x.toString()));
            optionEnum.add(x);
        }
        this.setLayout(new GridLayout(optionLabel.size(), 1));
        for (JLabel x : optionLabel) {
            this.add(x);
        }
        optionLabel.get(0).setText(Option.SELEZIONATO.toString() + optionLabel.get(0).getText());
        this.frame = frame;
        this.listener = new InputListener(this);
    }

    @Override
    public int getOptionSize() {
        return this.optionLabel.size();
    }

    @Override
    public JLabel getLabel(final int n) {
        return this.optionLabel.get(n);
    }

    @Override
    public Option getOption(final int n) {
        return this.optionEnum.get(n);
    }

    @Override
    public void enableCommand(final boolean enable) {
        if (enable) {
            frame.addKeyListener(listener);
        } else {
            frame.removeKeyListener(listener);
        }
    }
}
