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

    private ArrayList<JLabel> opzioniLabel = new ArrayList<>();
    private ArrayList<Opzioni> opzioniEnum = new ArrayList<>();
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
    public MenuImpl(final JFrame frame, final Opzioni... arg) {
        for (Opzioni x : arg) {
            opzioniLabel.add(menuFactory.createLabel(x.toString()));
            opzioniEnum.add(x);
        }
        this.setLayout(new GridLayout(opzioniLabel.size(), 1));
        for (JLabel x : opzioniLabel) {
            this.add(x);
        }
        opzioniLabel.get(0).setText(Opzioni.SELEZIONATO.toString() + opzioniLabel.get(0).getText());
        this.frame = frame;
        this.listener = new InputListener(this);
    }

    @Override
    public int getOptionSize() {
        return this.opzioniLabel.size();
    }

    @Override
    public JLabel getLabel(final int n) {
        return this.opzioniLabel.get(n);
    }

    @Override
    public Opzioni getOpzione(final int n) {
        return this.opzioniEnum.get(n);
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
