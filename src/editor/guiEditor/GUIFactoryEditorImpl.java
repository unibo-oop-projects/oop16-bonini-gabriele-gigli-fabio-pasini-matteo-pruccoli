package editor.guiEditor;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.Arrays;
import java.util.function.Consumer;
import javax.swing.JComboBox;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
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
        JComboBox<String> combo = new JComboBox<>();
        Arrays.asList(value).forEach(new Consumer<String>() {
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
        Arrays.asList(components).forEach(new Consumer<Component>() {

            @Override
            public void accept(Component t) {
                panel.add(t);
            }
        });
        return panel;
    }

    @Override
    public JMenuBar createJMenuBar(JMenu... components) {
        JMenuBar menu = new JMenuBar();
        Arrays.asList(components).forEach(new Consumer<JMenu>() {
            
            @Override
            public void accept(JMenu t) {
                menu.add(t);
            }
        });
        return menu;
    }
    
    @Override
    public JMenu createJMenu(String name, JMenuItem ...items ) {
        JMenu menu = new JMenu(name);
        Arrays.asList(items).forEach(new Consumer<JMenuItem>() {

            @Override
            public void accept(JMenuItem t) {
                menu.add(t);
            }
            
        });
        return menu;
    }


}
