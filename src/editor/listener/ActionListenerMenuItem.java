package editor.listener;

import static editor.GUIEditorImpl.EDITOR;
import static editor.GUIEditorImpl.CMB_COMMAND_ITEM;
import static editor.GUIEditorImpl.CMB_COMMAND_MOB;
import static editor.GUIEditorImpl.CMB_COMMAND_TILE;
import static editor.GUIEditorImpl.MENU_COMMAND_NEW;
import static editor.GUIEditorImpl.MENU_COMMAND_UNDO;
import static editor.GUIEditorImpl.MENU_COMMAND_LOAD;
import static editor.GUIEditorImpl.MENU_COMMAND_REDO;
import static editor.GUIEditorImpl.MENU_COMMAND_SAVE;
import static editor.GUIEditorImpl.MENU_COMMAND_SELECT_ALL;
import static editor.GUIEditorImpl.RDB_COMMAND_CLEAR;
import static editor.GUIEditorImpl.RDB_COMMAND_DRAW;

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
import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;
import editor.GUIEditorImpl.Tool;

public class ActionListenerMenuItem implements ActionListener {

    public static ActionListenerMenuItem listener = new ActionListenerMenuItem();

    private EditorImpl editor = EditorImpl.EDITOR;
    private int input = -1;

    @Override
    public void actionPerformed(ActionEvent e) {

        switch (e.getActionCommand()) {

        case MENU_COMMAND_LOAD:
            this.load();
            break;
        case MENU_COMMAND_SAVE:
            this.save();
            break;

        case MENU_COMMAND_NEW:
            this.newLevel();
            break;
        case MENU_COMMAND_UNDO:
            editor.undo();
            break;
        case MENU_COMMAND_REDO:
            editor.redo();
            break;
        case MENU_COMMAND_SELECT_ALL:
            this.selectAll();
            break;
        case RDB_COMMAND_CLEAR:
            EDITOR.setUsigTool(GUIEditorImpl.Tool.CLEAR);
            break;
        case RDB_COMMAND_DRAW:
            EDITOR.setUsigTool(GUIEditorImpl.Tool.DRAW);
            break;
        case CMB_COMMAND_ITEM:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditorImpl.CMB.OBJ);
            }
            break;
        case CMB_COMMAND_MOB:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditorImpl.CMB.MOB);
            }
            break;
        case CMB_COMMAND_TILE:
            if (EDITOR.getDeselectCMB()) {
                EDITOR.setSelectedCMB(GUIEditorImpl.CMB.TILE);
            }
            break;
        }

    }

    private void enableComponents() {
        EDITOR.enableCmb(CMB.MOB, true);
        EDITOR.setCmbSelectedIndex(CMB.TILE, -1);
        EDITOR.enableCmb(CMB.OBJ, true);
        EDITOR.setCmbSelectedIndex(CMB.OBJ, -1);
        EDITOR.enableCmb(CMB.TILE, true);
        EDITOR.setCmbSelectedIndex(CMB.MOB, -1);
        EDITOR.enableMenuItemLoad(true);
        EDITOR.enableMenuItemNew(true);
        EDITOR.enableMenuItemRedo(true);
        EDITOR.enablemenuItemSave(true);
        EDITOR.enableMenuItemSelectAll(true);
        EDITOR.enableMenuItemUndo(true);
        EDITOR.enableRdbTool(Tool.DRAW, true);
        EDITOR.enableRdbTool(Tool.CLEAR, true);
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
        EDITOR.setCmbSelectedIndex(CMB.MOB, -1);
        EDITOR.setCmbSelectedIndex(CMB.TILE, -1);
        EDITOR.enableCmb(CMB.MOB, false);
        EDITOR.enableCmb(CMB.OBJ, false);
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
