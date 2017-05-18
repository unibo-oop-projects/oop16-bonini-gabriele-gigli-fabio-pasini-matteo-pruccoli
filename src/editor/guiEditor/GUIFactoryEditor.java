package editor.guiEditor;

import java.awt.Component;
import java.awt.LayoutManager;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSlider;

public interface GUIFactoryEditor {

    JSlider createJSlider(int minValue, int maxValue, int defaultValue);

    JComboBox<String> createComboBox(List<String> value);

    JPanel createPanel(LayoutManager layout, Component... components);

    JMenuBar createJMenuBar(JMenu... components);

    JMenu createJMenu(String name, JMenuItem... items);
}
