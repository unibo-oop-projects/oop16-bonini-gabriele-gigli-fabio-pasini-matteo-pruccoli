package editor;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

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
import entity.mob.MobImpl;
import level.LevelImpl;
import level.tile.Tile;
import level.tile.TileImpl;

public class GUIEditor {

    public static GUIEditor EDITOR = new GUIEditor();
    public static final String menuCommandNew = "New";
    public static final String menuCommnadLoad = "Load";
    public static final String menuCommnadSave = "Save";
    public static final String menuCommandUndo = "Undo";
    public static final String menuCommnadRedo = "Redo";
    public static final String menuCommnadSelectAll = "Select all";
    public static final String rdbCommandClear = "Clear";
    public static final String rdbCommandDraw = "Draw";
    
    private JPanel option;
    private JPanel mappa = new JPanel();
    private JPanel main = new JPanel();
    private Canvas canvas = new Canvas();
    private boolean allSelected = false;
    
    private JMenu file;
    private JMenu edit;
    private JMenu menuTool;
    private JMenuItem menuItemNew;
    private JMenuItem menuItemLoad;
    private JMenuItem menuItemSave;
    private JMenuItem menuItemUndo;
    private JMenuItem menuItemRedo;
    private JMenuItem menuItemSelectAll;
    private JRadioButtonMenuItem draw;
    private JRadioButtonMenuItem clear;
    
    private JSlider sco;
    private JSlider lum;
    private JComboBox<String> cmbTile;
    private JComboBox<String> cmbMob;
    private JComboBox<String> cmbObject;
    private boolean exit = false;
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();
    private Tool tool = null;
    private CMB selectedCMB = null;
    
    public enum Tool {
        DRAW, CLEAR;
    }

    public enum CMB {
        MOB, TILE, OBJ;
    }
    
    public GUIEditor() {

        JFrame frame = new JFrame();
        frame.setSize(300 * 3, 300 * 3 * 9 / 16);

        frame.addWindowListener(new WindowsListenerFrame());

        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(false);
        main.setLayout(new BorderLayout());

        option = createOpzioni();
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
        int width = (int) frame.getSize().getWidth(), height = (int) frame.getSize().getHeight();
        mappa.setPreferredSize(new Dimension(width * 70 / 100, height * 70 / 100));
        mappa.setBackground(new Color(0xffffff));
        mappa.add(canvas);
        mappa.setVisible(false);
        frame.setVisible(true);
        frame.setContentPane(main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public int getCmbMobIndex() {
        return this.cmbMob.getSelectedIndex();
    }
    
    public int getCmbItemIndex() {
        return this.cmbObject.getSelectedIndex();
    }
    
    public int getCmbTileIndex() {
        return this.cmbTile.getSelectedIndex();
    }
    
    public boolean getAllSelected () {
        return this.allSelected;
    }
    
    public CMB getSelectedcmbType () {
        return selectedCMB;
    }
    
    public int getLuminosity() {
        return this.lum.getValue();
    }
    
    public int getSco() {
        return this.sco.getValue();
    }
    
    public Tool getUsignTool() {
        return this.tool;
    }
    
    public boolean setAllSelected () {
        return this.allSelected;
    }
    
    public void setSelectedCMB(CMB cmb) {
        this.selectedCMB = cmb;
    }
    
    public void setUsigTool(Tool usingTool){
        this.tool = usingTool;
    }
    
    public void setCmbMobsSelectedIndex(final int index) {
        this.cmbMob.setSelectedIndex(index);
    }
    
    public void setCmbTilesSelectedIndex(final int index) {
        this.cmbTile.setSelectedIndex(index);
    }
    
    public void setAllSelect(final boolean selected) {
        this.allSelected = selected;
    }
    
    public void enableRdbDraw (boolean enable) {
        this.draw.setEnabled(enable);
    }
    
    public void enableRdbClear (boolean enable) {
        this.clear.setEnabled(enable);
    }

    public void enableMenuItemNew(boolean enable) {
        menuItemNew.setEnabled(enable);
        
    }
    public void enablemenuItemSave(boolean enable) {
        menuItemSave.setEnabled(enable);
        
    }
    public void enableMenuItemLoad(boolean enable) {
        menuItemLoad.setEnabled(enable);
        
    }
    public void enableMenuItemUndo(boolean enable) {
        menuItemUndo.setEnabled(enable);
        
    }
    public void enableMenuItemRedo(boolean enable) {
        menuItemRedo.setEnabled(enable);
        
    }
    public void enableMenuItemSelectAll(boolean enable) {
        menuItemSelectAll.setEnabled(enable);
        
    }

    public void enableCmbTile(final boolean enable) {
        cmbTile.setEditable(enable);
    }

    public void enableCmbMob(final boolean enable) {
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
        lum = factory.createJSlider(0, 100, 0);
        sco = factory.createJSlider(0, 100, 0);

        option.add(factory.createPanel(2, 1, new JLabel("Luminosità"), lum));

        option.add(factory.createPanel(2, 1, new JLabel("Velocità scorrimento"), sco));

        Checkbox griglia = new Checkbox("Griglia", false);

        option.add(griglia);
        List<String> name = new ArrayList<>();
        TileImpl.getTiles().forEach(new Consumer<Tile>() {
            @Override
            public void accept(Tile t) {
                name.add(t.getName());
            }
        });
        option.add(factory.createPanel(0, 0, new JLabel("Tiles:"),
                cmbTile = factory.createComboBox(name)));
        name.clear();

        option.add(factory.createPanel(0, 0, new JLabel("Mobs:"),
                cmbMob = factory.createComboBox(new ArrayList<>())));

        option.add(factory.createPanel(0, 0, new JLabel("Items:"),
                cmbObject = factory.createComboBox(new ArrayList<>())));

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
        draw = new JRadioButtonMenuItem("Draw");
        clear = new JRadioButtonMenuItem("Clear");
        draw.setActionCommand(rdbCommandDraw);
        clear.setActionCommand(rdbCommandClear);
        draw.addActionListener(listener);
        clear.addActionListener(listener);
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
