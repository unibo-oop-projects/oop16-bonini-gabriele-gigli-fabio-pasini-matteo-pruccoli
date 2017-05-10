package editor.guiEditor;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JSlider;

public class GUIFactoryEditorImpl implements GUIFactoryEditor{

    @Override
    public JSlider createJSlider(int minValue, int maxValue, int defaultValue) {
        JSlider slider = new JSlider();
        slider.setMaximum(maxValue);
        slider.setMinimum(minValue);
        slider.setValue(defaultValue);
        return slider;
    }

    @Override
    public JComboBox<String> createComboBox(String... value) {
        List<String> string = Arrays.asList(value);
        
        JComboBox<String> combo = new JComboBox<>();
        string.forEach(new Consumer<String>() {
            @Override
            public void accept(String t) {
               combo.addItem(t);
            }
        });
        
        return combo;
    }

    @Override
    public JPanel createPanel(int rows, int columns, Component... components) {
        JPanel panel = new JPanel((rows != 0 && columns != 0) ? new GridLayout(rows, columns) : new FlowLayout());
        List<Component> comp = Arrays.asList(components);
        
        comp.forEach(new Consumer<Component>() {

            @Override
            public void accept(Component t) {
                panel.add(t);
            }
        });
        return panel;
    }


}
