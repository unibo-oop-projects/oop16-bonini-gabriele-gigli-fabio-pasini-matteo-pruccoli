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
import static editor.listener.ActionListenerMenuItem.listener;
import editor.guiEditor.GUIFactoryEditor;
import editor.guiEditor.GUIFactoryEditorImpl;
import editor.listener.WindowsListenerFrame;

public class GUIEditor {
    
    public static GUIEditor EDITOR = new GUIEditor(); 
    public static final String menuCommandNew = "New";
    public static final String menuCommnadLoad = "Load";
    public static final String menuCommnadSave = "Save";
    public static final String menuCommandUndo = "Undo";
    public static final String menuCommnadRedo = "Redo";
    public static final String menuCommnadSelectAll = "Select all";
    
    private JPanel option;
    private JPanel mappa = new JPanel();
    private JPanel main = new JPanel();
    private Canvas canvas = new Canvas();
    
    private JMenu file;
    private JMenu edit;
    private JMenu menuTool;
    private JMenuItem menuItemNew;
    private JMenuItem menuItemLoad;
    private JMenuItem menuItemSave;
    JMenuItem menuItemUndo;
    JMenuItem menuItemRedo;
    JMenuItem menuItemSelectAll;
    
    private JComboBox<String> cmbTile;
    private JComboBox<String> cmbMob;
    private JComboBox<String> cmbObject;
    private boolean exit = false;
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();
    private Tool tool = null;
    
    private enum Tool {
        DRAW, CLEAR;
    }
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
    
    public void enableMenuItem(final String actionCommand, final boolean enable) {
        switch (actionCommand) {
        case menuCommandNew:
            menuItemNew.setEnabled(enable);
            break;
        case menuCommnadSave:
            menuItemSave.setEnabled(enable);
            break;
        case menuCommnadLoad:
            menuItemLoad.setEnabled(enable);
            break;
        case menuCommandUndo:
            menuItemUndo.setEnabled(enable);
            break;
        case menuCommnadRedo:
            menuItemRedo.setEnabled(enable);
            break;
        case menuCommnadSelectAll:
            menuItemSelectAll.setEnabled(enable);
            break;
        default:
            break;
        }
    }
    
    public void enableCmbTile (final boolean enable) {
        cmbTile.setEditable(enable);
    }
    
    public void enableCmbMob (final boolean enable) {
        cmbMob.setEnabled(enable);

    }
    
    public void enableCmbObjects(final boolean enable) {
        cmbObject.setEnabled(enable);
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
        
        menuTool = setTool();

        return factory.createJMenuBar(file, edit, menuTool);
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
        menuItemNew = new JMenuItem(menuCommandNew);
        menuItemLoad = new JMenuItem(menuCommnadLoad);
        menuItemSave = new JMenuItem(menuCommnadSave);
        menuItemNew.setActionCommand(menuCommandNew);
        menuItemLoad.setActionCommand(menuCommnadLoad);
        menuItemSave.setActionCommand(menuCommnadSave);
        menuItemNew.addActionListener(listener);
        menuItemLoad.addActionListener(listener);
        menuItemSave.addActionListener(listener);
        menuItemSave.setEnabled(false);
        return factory.createJMenu("File", menuItemNew, menuItemLoad, menuItemSave);
        
    }
    
    private JMenu setEdit() {
        menuItemUndo = new JMenuItem(menuCommandNew);
        menuItemRedo = new JMenuItem(menuCommnadRedo);
        menuItemSelectAll = new JMenuItem(menuCommnadSelectAll);
        menuItemUndo.setActionCommand(menuCommandUndo);
        menuItemRedo.setActionCommand(menuCommnadRedo);
        menuItemSelectAll.setActionCommand(menuCommnadSelectAll);
        menuItemUndo.addActionListener(listener);
        menuItemRedo.addActionListener(listener);
        menuItemSelectAll.addActionListener(listener);
        menuItemUndo.setEnabled(false);
        menuItemRedo.setEnabled(false);
        menuItemSelectAll.setEnabled(false);
        
        return factory.createJMenu("Edit", menuItemUndo, menuItemRedo, menuItemSelectAll);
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

    }
}
