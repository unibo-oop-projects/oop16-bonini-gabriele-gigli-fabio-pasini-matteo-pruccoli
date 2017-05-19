package editor.listener;

import static editor.GUIEditor.EDITOR;
import static editor.GUIEditor.cmbCommandItem;
import static editor.GUIEditor.cmbCommandMob;
import static editor.GUIEditor.cmbCommandTile;
import static editor.GUIEditor.menuCommandNew;
import static editor.GUIEditor.menuCommandUndo;
import static editor.GUIEditor.menuCommnadLoad;
import static editor.GUIEditor.menuCommnadRedo;
import static editor.GUIEditor.menuCommnadSave;
import static editor.GUIEditor.menuCommnadSelectAll;
import static editor.GUIEditor.rdbCommandClear;
import static editor.GUIEditor.rdbCommandDraw;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import editor.EditorImpl;
import editor.GUIEditor;

public class ActionListenerMenuItem implements ActionListener {

    public static ActionListenerMenuItem listener = new ActionListenerMenuItem();

    private EditorImpl editor = EditorImpl.EDITOR;
    private int input = -1;

    @Override
    public void actionPerformed(ActionEvent e) {

        switch (e.getActionCommand()) {

        case menuCommnadLoad:
            this.load();
            break;
        case menuCommnadSave:
            this.save();
            break;

        case menuCommandNew:
            this.newLevel();
            break;
        case menuCommandUndo:
            editor.undo();
            break;
        case menuCommnadRedo:
            editor.redo();
            break;
        case menuCommnadSelectAll:
            this.selectAll();
            break;
        case rdbCommandClear:
            EDITOR.setUsigTool(GUIEditor.Tool.CLEAR);
            break;
        case rdbCommandDraw:
            EDITOR.setUsigTool(GUIEditor.Tool.DRAW);
            break;
        case cmbCommandItem:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditor.CMB.OBJ);
            }
            break;
        case cmbCommandMob:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditor.CMB.MOB);
            }
            break;
        case cmbCommandTile:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditor.CMB.TILE);
            }
            break;
        }

    }

    private void enableComponents() {
        EDITOR.enableCmbMob(true);
        EDITOR.setCmbMobsSelectedIndex(-1);
        EDITOR.enableCmbObjects(true);
        EDITOR.setCmbItemsSelectedIndex(-1);
        EDITOR.enableCmbTile(true);
        EDITOR.setCmbTilesSelectedIndex(-1);
        EDITOR.enableMenuItemLoad(true);
        EDITOR.enableMenuItemNew(true);
        EDITOR.enableMenuItemRedo(true);
        EDITOR.enablemenuItemSave(true);
        EDITOR.enableMenuItemSelectAll(true);
        EDITOR.enableMenuItemUndo(true);
        EDITOR.enableRdbClear(true);
        EDITOR.enableRdbDraw(true);
        EDITOR.enableRdbDraw(true);
    }

    private void load() {
        /* directory dove ci sono gli eseguibili */
        JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
        int input = j.showOpenDialog(null);
        if (input == JFileChooser.APPROVE_OPTION) {
            editor.loadLevel(j.getSelectedFile().getName());
            enableComponents();
        }
    }

    private void newLevel() {
        JPanel myPanel = new JPanel();
        JSpinner width = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
        JSpinner height = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
        myPanel.add(new JLabel("Width"));
        myPanel.add(width);
        myPanel.add(new JLabel("Height"));
        myPanel.add(height);
        int input = JOptionPane.showConfirmDialog(null, myPanel, "Creazione livello", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (input == JOptionPane.OK_OPTION) {
            editor.newLevel(new Dimension((int) width.getValue(), (int) height.getValue()));
            enableComponents();
        }
    }

    private void selectAll() {
        EDITOR.setAllSelect(true);
        EDITOR.setCmbMobsSelectedIndex(-1);
        EDITOR.setCmbTilesSelectedIndex(-1);
        EDITOR.enableCmbMob(false);
        EDITOR.enableCmbObjects(false);
    }

    private void save() {
        if (editor.getLevel().getPlayer() == null) {
            JOptionPane.showMessageDialog(null, "Nel livello non è presente un player, inseriscilo prima di continuare",
                    "Errore di salvataggio", JOptionPane.WARNING_MESSAGE);
        } else {
            JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
            int input = j.showSaveDialog(null);
            if (input == JFileChooser.APPROVE_OPTION) {
                editor.save(j.getSelectedFile());
            }
        }
    }

}
