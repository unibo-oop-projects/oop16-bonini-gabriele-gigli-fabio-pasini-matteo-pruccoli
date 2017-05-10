package editor.guiEditor;

import java.awt.Component;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JSlider;

public interface GUIFactoryEditor {
    
    JSlider createJSlider(int minValue, int maxValue,  int defaultValue);
    
    JComboBox<String> createComboBox(String ... value);
    
    JPanel createPanel(int rows, int colum, Component ... components);
}
