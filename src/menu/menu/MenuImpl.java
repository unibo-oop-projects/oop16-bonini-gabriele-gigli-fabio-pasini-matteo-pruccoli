package menu.menu;

import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;

import editor.guiEditor.GUIFactoryEditorImpl;
import menu.guifactory.GUIFactoryMenu;
import menu.guifactory.GUIFactoryMenuImpl;
import menu.listener.InputListener;
import menu.model.ModelMenu;
import menu.model.ModelMenuImpl;
import statistics.StatisticsImpl;

/**
 * Implementazione dell'interfaccia Menu, crea un oggetto menu con i comandi
 * speificati per parametro.
 */
public class MenuImpl extends JPanel implements Menu {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private ArrayList<JLabel> optionLabel = new ArrayList<>();
    private JPanel menuPanel = new JPanel();
    private JPanel commandPanel;
    private InputListener listener;
    private JPanel statsPanel;
    private boolean canSetDiff = false;
    private final GUIFactoryMenu menuFactory = new GUIFactoryMenuImpl();
    private ModelMenu model = new ModelMenuImpl();
    private JLabel lblbDiff = menuFactory.createLabel(model.getDifficulty().toString());
    private final String selected = ">";
    /**
     * @param arg
     *            comandi da assegnare allo specifico menu
     */
    public MenuImpl(final Option... arg) {
        for (Option x : arg) {
            if (x.equals(Option.DIFF)) {
                this.canSetDiff = true;
            }
            optionLabel.add(menuFactory.createLabel(x.toString()));
            model.addOption(x);
        }
        int sizeLayout = optionLabel.size() + (canSetDiff ? 1 : 0);
        menuPanel.setLayout(new GridLayout(sizeLayout, 1));
        for (JLabel x : optionLabel) {
            menuPanel.add(x);
            if (x.getText().equals(Option.DIFF.toString())) {
                menuPanel.add(lblbDiff);
            }
        }

        optionLabel.get(0).setText(selected + optionLabel.get(0).getText());

        this.listener = new InputListener(this, model);
        this.add(menuPanel);
        commandPanel = this.setMenuCommands();
        this.add(commandPanel);
        commandPanel.setVisible(false);
        model.setIndex(0);
        model.setShowCommand(false);
        model.setShowStats(false);
    }

    @Override
    public JLabel getLabel(final int n) {
        return this.optionLabel.get(n);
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
    public void showCommand() {
        if (model.isShowCommand()) {
            commandPanel.setVisible(true);
            menuPanel.setVisible(false);
        } else {
           commandPanel.setVisible(false);
           menuPanel.setVisible(true);
        }
    }

    @Override
    public void showStats() {
        if (model.isShowStats()) {
            statsPanel = setMenuStats();
            this.add(statsPanel);
            statsPanel.setVisible(true);
            menuPanel.setVisible(false);
        } else {
            statsPanel.setVisible(false);
            menuPanel.setVisible(true);
        }
    }

    @Override
    public void setDiff() {
        if (canSetDiff) {
            this.lblbDiff.setText(model.getDifficulty().toString());
        }
    }

    @Override
    public void changeSelected(final boolean up) {
        int currentIndex = model.getIndex();
        int go = up ? -1 : +1;
        String newString;
        String oldString = getLabel(currentIndex).getText().substring(selected.toString().length());
        if (!(up && currentIndex <= 0) && !(!up && currentIndex >= model.getNumOption() - 1)) {
            newString = selected + getLabel(currentIndex + go).getText();
            getLabel(currentIndex).setText(oldString);
            getLabel(currentIndex + go).setText(newString);
        }

    }
    private JPanel setMenuCommands() {
        final int nRows = 3;
        final int nColumns = 1;
        GUIFactoryEditorImpl factory = new GUIFactoryEditorImpl();
        return factory.createPanel(new GridLayout(nRows, nColumns), menuFactory.createLabel("WASD or ARROWS to move"),
                menuFactory.createLabel("SPACE to attack"), menuFactory.createLabel("MOUSE SX or MOUSE DX to shoot"));
    }

    private JPanel setMenuStats() {
        final int nRows = 5;
        final int nColumns = 1;
        StatisticsImpl.getStatistics().save();
        GUIFactoryEditorImpl factory = new GUIFactoryEditorImpl();
        return factory.createPanel(new GridLayout(nRows, nColumns),
                menuFactory.createLabel("N. of kill: " + String.valueOf(StatisticsImpl.getStatistics().getKill())),
                menuFactory.createLabel("Time played: " + String.valueOf(StatisticsImpl.getStatistics().getTime())),
                menuFactory.createLabel("Max score: " + String.valueOf(StatisticsImpl.getStatistics().getMaxScore())),
                menuFactory.createLabel("Projectile shoots: " + String.valueOf(StatisticsImpl.getStatistics().getProjectile())),
                menuFactory.createLabel("Steps: " + String.valueOf(StatisticsImpl.getStatistics().getSteps())));
    }
}
