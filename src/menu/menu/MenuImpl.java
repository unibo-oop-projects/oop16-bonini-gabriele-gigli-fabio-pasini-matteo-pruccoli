package menu.menu;

import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import editor.guiEditor.GUIFactoryEditorImpl;
import menu.guifactory.GUIFactoryMenuImpl;
import menu.listener.InputListener;
import statistics.StatisticsImpl;

/**
 * Implementazione dell'interfaccia Menu, crea un oggetto menu con i comandi
 * speificati per parametro.
 */
public class MenuImpl extends JPanel implements Menu {

    private ArrayList<JLabel> optionLabel = new ArrayList<>();
    private ArrayList<Option> optionEnum = new ArrayList<>();
    private JPanel menuPanel = new JPanel();
    private JPanel commandPanel;
    private InputListener listener;
    private JPanel statsPanel;
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private final GUIFactoryMenuImpl menuFactory = new GUIFactoryMenuImpl();

    /**
     * @param arg
     *            comandi da assegnare allo specifico menu
     */
    public MenuImpl(final Option... arg) {
        for (Option x : arg) {
            optionLabel.add(menuFactory.createLabel(x.toString()));
            optionEnum.add(x);
        }
        menuPanel.setLayout(new GridLayout(optionLabel.size(), 1));
        for (JLabel x : optionLabel) {
            menuPanel.add(x);
        }
        
        optionLabel.get(0).setText(Option.SELECTED.toString() + optionLabel.get(0).getText());
        
        this.listener = new InputListener(this);
        this.add(menuPanel);
        commandPanel = this.setMenuCommands();
        this.add(commandPanel = this.setMenuCommands());
        commandPanel.setVisible(false);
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

            this.setFocusable(true);
            this.requestFocusInWindow();
            this.addKeyListener(listener);
        } else {
            this.removeKeyListener(listener);
        }
    }

    @Override
    public void showCommand(boolean show) {
        if (show) {
            commandPanel.setVisible(true);
            menuPanel.setVisible(false);
        } else {
           commandPanel.setVisible(false);
           menuPanel.setVisible(true);
        }
    }
    
    @Override
    public void showStats(boolean show) {
        if (show) {
            this.add(statsPanel = setMenuStats());
            statsPanel.setVisible(true);
            menuPanel.setVisible(false);
        } else {
           statsPanel.setVisible(false);
           menuPanel.setVisible(true);
        }
    }
    
    
    private JPanel setMenuCommands() {
        GUIFactoryEditorImpl factory = new GUIFactoryEditorImpl();
        return factory.createPanel(3, 1, menuFactory.createLabel("WASD or ARROWS to move"),
                menuFactory.createLabel("SPACE to attack"),
                menuFactory.createLabel("MOUSE SX or MOUSE DX to shoot")
                );
    }
    
    
    private JPanel setMenuStats() {
        StatisticsImpl.STATISTIC.save();
        GUIFactoryEditorImpl factory = new GUIFactoryEditorImpl();
        return factory.createPanel(5, 1, menuFactory.createLabel("N. of kill: " + String.valueOf(StatisticsImpl.STATISTIC.getKill())),
                                    menuFactory.createLabel("Time played: " + String.valueOf(StatisticsImpl.STATISTIC.getTime())),
                                    menuFactory.createLabel("Max score: " + String.valueOf(StatisticsImpl.STATISTIC.getMaxScore())),
                                    menuFactory.createLabel("Projectile shoots: " + String.valueOf(StatisticsImpl.STATISTIC.getProjectile())),
                                    menuFactory.createLabel("Steps: " + String.valueOf(StatisticsImpl.STATISTIC.getSteps())));
    }
}
