package editor.listener;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

import editor.GUIEditor;

public class WindowsListenerFrame extends WindowAdapter {

    private boolean exit = false;

    @Override
    public void windowClosing(WindowEvent e) {
        if (/* getLevel() != null */ true) {
            int input = JOptionPane.showConfirmDialog(null, "Salvare le modifiche apportate?", "Salvataggio modifiche",
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (input == JOptionPane.OK_OPTION || input == JOptionPane.CANCEL_OPTION) {
                // salva
                GUIEditor.EDITOR.setExit(true);
            } else {
                GUIEditor.EDITOR.setExit(false);
            }
        }
    }
}
