package editor;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSlider;

import editor.guiEditor.GUIFactoryEditor;
import editor.guiEditor.GUIFactoryEditorImpl;
import editor.listener.WindowsListenerFrame;

public class GUIEditor {
    
    public static GUIEditor EDITOR = new GUIEditor(); 
    
    private JPanel option;
    private JPanel mappa = new JPanel();
    private JPanel main = new JPanel();
    private Canvas canvas = new Canvas();
    private JMenu file;
    private JMenu edit;
    private JMenu tool;
    private JComboBox<String> cmbTile;
    private JComboBox<String> cmbMob;
    private JComboBox<String> cmbObject;
    private boolean exit = false;
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();
    
    public GUIEditor () {

        JFrame frame = new JFrame();
        frame.setSize(300 * 3, 300 * 3 * 9 /16);
        
        frame.addWindowListener(new WindowsListenerFrame());
        
        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(false);
        main.setLayout(new BorderLayout());
        
        option = createOpzioni();
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
        int width = (int) frame.getSize().getWidth(), height = (int)frame.getSize().getHeight();
        mappa.setPreferredSize(new Dimension(width * 70 /100, height * 70 /100));
        mappa.setBackground(new Color(0xffffff));
        mappa.add(canvas);
        mappa.setVisible(false);
        frame.setVisible(true);
        frame.setContentPane(main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void enableCmbTile (boolean enable) {
        if (enable) {
            cmbTile.setEnabled(true);
        } else {
            cmbTile.setEnabled(false);
        }
    }
    
    public void enableCmbMob (boolean enable) {
        if (enable) {
            cmbMob.setEnabled(true);
        } else {
            cmbMob.setEnabled(false);
        }
    }
    
    public void enableCmbObjects(boolean enable) {
        if (enable){
            cmbObject.setEnabled(true);
        } else {
            cmbObject.setEnabled(false);
        }
    }
    
    public int getIndexSelectedTile() {
        return cmbTile.getSelectedIndex();
    }
    
    public int getIndexSelectedMob() {
        return cmbMob.getSelectedIndex();
    }
    
    public int getIndexSelectedObject() {
        return cmbObject.getSelectedIndex();
    }
    
    public boolean getExit() {
        return this.exit;
    }
    
    public void setExit(boolean exit) {
        this.exit = exit;
    }
    private JMenuBar createJMenuBar() {
        
        file = setFile();
        
        edit = setEdit();
        
        tool = setTool();

        return factory.createJMenuBar(file, edit, tool);
    }
    
    private JPanel createOpzioni() {
        JPanel option = new JPanel(new GridLayout(6, 1));
        JSlider lum = factory.createJSlider(0, 100, 0);
        JSlider sco = factory.createJSlider(0, 100, 0);
        
        option.add(factory.createPanel(2, 1, new JLabel("Luminosità"), lum));
        
        option.add(factory.createPanel(2, 1, new JLabel("Velocità scorrimento"), sco));
        
        Checkbox griglia = new Checkbox("Griglia", false);
        
        option.add(griglia);
        
        option.add(factory.createPanel(0,0, new JLabel("Tiles:"), cmbTile = factory.createComboBox("value1", "value2", "value3")));
        
        option.add(factory.createPanel(0,0, new JLabel("Mobs:"), cmbMob = factory.createComboBox("value1", "value2", "value3")));
        
        option.add(factory.createPanel(0,0, new JLabel("Items:"), cmbObject = factory.createComboBox("value1", "value2", "value3")));

        return option;
    }
    
    private JMenu setFile() {
        JMenuItem nuovo = new JMenuItem("Nuovo");
        JMenuItem carica = new JMenuItem("Carica");
        JMenuItem salva = new JMenuItem("Salva");
        salva.setEnabled(false);
        return factory.createJMenu("File", nuovo, carica, salva);
        
    }
    
    private JMenu setEdit() {
        JMenuItem annulla = new JMenuItem("Annulla");
        JMenuItem ripeti = new JMenuItem("Ripeti");
        JMenuItem seleziona = new JMenuItem("Seleziona tutto");

        annulla.setEnabled(false);
        ripeti.setEnabled(false);
        seleziona.setEnabled(false);
        
        return factory.createJMenu("Edit", annulla, ripeti, seleziona);
    }
    
    private JMenu setTool() {
        ButtonGroup group = new ButtonGroup();
        JRadioButtonMenuItem draw = new JRadioButtonMenuItem("Draw");
        JRadioButtonMenuItem clear = new JRadioButtonMenuItem("Clear");
        
        group.add(clear);
        clear.setEnabled(false);
        group.add(draw);
        draw.setEnabled(false);
        clear.setEnabled(false);
        
        return factory.createJMenu("Tools", draw, clear);
    }
    
    public static void main(String[] agrv) {
        new GUIEditor();
    }
}
