package editor.listener;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import editor.EditorImpl;
import editor.model.ModelEditorImpl;
/**
 * Listener per chiusura frame.
 */
public class WindowsListenerFrame extends WindowAdapter {

    @Override
    public void windowClosing(final WindowEvent e) {
        if (EditorImpl.EDITOR.getLevel() != null) {
            int input = JOptionPane.showConfirmDialog(null, "Salvare le modifiche apportate?", "Salvataggio modifiche",
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (input == JOptionPane.OK_OPTION) {
                EditorImpl.EDITOR.confirmSave();
            } else if (input == JOptionPane.NO_OPTION) {
                ModelEditorImpl.getModelEditor().setExit(true);
            }
        } else {
            ModelEditorImpl.getModelEditor().setExit(true);
        }
    }
}
