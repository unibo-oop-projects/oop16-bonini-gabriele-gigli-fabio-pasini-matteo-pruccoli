package editor.listener;

import static editor.GUIEditorImpl.CMB_COMMAND_ITEM;
import static editor.GUIEditorImpl.CMB_COMMAND_MOB;
import static editor.GUIEditorImpl.CMB_COMMAND_TILE;
import static editor.GUIEditorImpl.GUI_EDITOR;
import static editor.GUIEditorImpl.MENU_COMMAND_LOAD;
import static editor.GUIEditorImpl.MENU_COMMAND_NEW;
import static editor.GUIEditorImpl.MENU_COMMAND_REDO;
import static editor.GUIEditorImpl.MENU_COMMAND_SAVE;
import static editor.GUIEditorImpl.MENU_COMMAND_SELECT_ALL;
import static editor.GUIEditorImpl.MENU_COMMAND_UNDO;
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
import editor.model.ModelEditorImpl;

public class ActionListenerMenuItem implements ActionListener {

    private EditorImpl editor = EditorImpl.EDITOR;

    @Override
    public void actionPerformed(ActionEvent e) {

        switch (e.getActionCommand()) {

        case MENU_COMMAND_LOAD:
            this.load();
            break;
        case MENU_COMMAND_SAVE:
            GUIEditorImpl.GUI_EDITOR.save(false);
            break;

        case MENU_COMMAND_NEW:
            this.newLevel();
            break;
        case MENU_COMMAND_UNDO:
            editor.undo();
            GUIEditorImpl.GUI_EDITOR.enableMenuItemRedo(true);
            break;
        case MENU_COMMAND_REDO:
            editor.redo();
            GUIEditorImpl.GUI_EDITOR.enableMenuItemUndo(true);
            break;
        case MENU_COMMAND_SELECT_ALL:
            this.selectAll();
            break;
        case RDB_COMMAND_CLEAR:
            ModelEditorImpl.model.setUsingTool(GUIEditorImpl.Tool.CLEAR);
            GUI_EDITOR.setCmbIndex(CMB.MOB, -1);
            GUI_EDITOR.setCmbIndex(CMB.OBJ, -1);
            GUI_EDITOR.setCmbIndex(CMB.TILE, -1);
            break;
        case RDB_COMMAND_DRAW:
            ModelEditorImpl.model.setUsingTool(GUIEditorImpl.Tool.DRAW);
            break;
        }

    }
    private void enableComponents() {
        GUI_EDITOR.enableCmb(CMB.MOB, true);
        GUI_EDITOR.setCmbIndex(CMB.TILE, -1);
        GUI_EDITOR.enableCmb(CMB.OBJ, true);
        GUI_EDITOR.setCmbIndex(CMB.OBJ, -1);
        GUI_EDITOR.enableCmb(CMB.TILE, true);
        GUI_EDITOR.setCmbIndex(CMB.MOB, -1);
        GUI_EDITOR.enableMenuItemLoad(true);
        GUI_EDITOR.enableMenuItemNew(true);
        GUI_EDITOR.enablemenuItemSave(true);
        GUI_EDITOR.enableMenuItemSelectAll(true);
        GUI_EDITOR.enableRdbTool(Tool.DRAW, true);
        GUI_EDITOR.enableRdbTool(Tool.CLEAR, true);
    }

    private void load() {
        /* directory dove ci sono gli eseguibili */
        JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
        int input = j.showOpenDialog(null);
        if (input == JFileChooser.APPROVE_OPTION) {
            editor.loadLevel(j.getSelectedFile().getName());
            enableComponents();
        }
        ModelEditorImpl.model.setModifiedAfterSave(false);
        GUI_EDITOR.setSelectedCMB(CMB.TILE);
        GUI_EDITOR.setCmbIndex(CMB.TILE,0);
        GUI_EDITOR.setDraw();
    }

    private void newLevel() {
        if (ModelEditorImpl.model.getModifiedAfterSave()){
            int input = JOptionPane.showConfirmDialog(null, "Salvare le modifiche apportate?", "Salvataggio modifiche",
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (input == JOptionPane.OK_OPTION) {
                GUIEditorImpl.GUI_EDITOR.save(false);
                this.createNewLevel();
            } else if (input == JOptionPane.NO_OPTION) {
                this.createNewLevel();
            }
        } else {
            this.createNewLevel();
        }
        ModelEditorImpl.model.setModifiedAfterSave(false);
        GUI_EDITOR.setSelectedCMB(CMB.TILE);
        GUI_EDITOR.setCmbIndex(CMB.TILE,0);
        GUI_EDITOR.setDraw();
    }

    private void createNewLevel() {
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
        ModelEditorImpl.model.setAllSelected(true);
        GUI_EDITOR.setCmbIndex(CMB.MOB, -1);
        GUI_EDITOR.setCmbIndex(CMB.TILE, -1);
        GUI_EDITOR.setCmbIndex(CMB.OBJ, -1);
        GUI_EDITOR.enableCmb(CMB.MOB, false);
        GUI_EDITOR.enableCmb(CMB.OBJ, false);
        GUI_EDITOR.enableCmb(CMB.TILE, false);
    }

}
