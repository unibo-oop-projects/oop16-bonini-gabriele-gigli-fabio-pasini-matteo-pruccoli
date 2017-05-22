package editor.listener;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

import editor.EditorImpl;
import editor.GUIEditorImpl;

public class WindowsListenerFrame extends WindowAdapter {

    @Override
    public void windowClosing(WindowEvent e) {
        if (EditorImpl.EDITOR.getLevel() != null) {
            int input = JOptionPane.showConfirmDialog(null, "Salvare le modifiche apportate?", "Salvataggio modifiche",
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (input == JOptionPane.OK_OPTION) {
                GUIEditorImpl.EDITOR.save();
                GUIEditorImpl.EDITOR.setExit(true);
            } else if (input == JOptionPane.NO_OPTION) {
                GUIEditorImpl.EDITOR.setExit(true);
            }
        } else {
            GUIEditorImpl.EDITOR.setExit(true);
        }
    }
}
