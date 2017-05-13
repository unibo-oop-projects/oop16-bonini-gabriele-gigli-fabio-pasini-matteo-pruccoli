package editor.listener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import static editor.GUIEditor.*;

public class ActionListenerMenuItem implements ActionListener{
    
    public static ActionListenerMenuItem listener = new ActionListenerMenuItem();
    
    private int[] tiles;
    private int[] mobItems;
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {

        case menuCommnadLoad:
            break;
        case menuCommnadSave:
            break;
            
        case menuCommandNew:
            JPanel myPanel = new JPanel();
            JSpinner width = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
            JSpinner height = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
            myPanel.add(new JLabel("Width"));
            myPanel.add(width);
            myPanel.add(new JLabel("Height"));
            myPanel.add(height);
            int input = JOptionPane.showConfirmDialog(null, myPanel, "Create level", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
            if (input == JOptionPane.OK_OPTION) {
              tiles = new int[(int) width.getValue() * (int) height.getValue()];
              mobItems = new int[(int) width.getValue() * (int) height.getValue()];
              Arrays.fill(tiles, 0xFF000000);
              Arrays.fill(mobItems, 0xFF000000);
              //crea livello e aggiorna history
              //enableComponents();
            }
            break;

        case menuCommandUndo:
            break;
        case menuCommnadRedo:
            break;
        case menuCommnadSelectAll:
            break;
        }
        
        
        
    }

}
