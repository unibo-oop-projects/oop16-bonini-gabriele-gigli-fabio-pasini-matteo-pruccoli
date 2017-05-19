package editor;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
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
import editor.listener.MouseListenerCanvas;
import editor.listener.WindowsListenerFrame;
import entity.Entity;
import entity.items.Items;
import entity.mob.Mob;
import game.Game;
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
    public static final String cmbCommandMob = "cmbMob";
    public static final String cmbCommandItem = "cmbItem";
    public static final String cmbCommandTile = "cmbTile";
    
    private JPanel option;
    private Canvas mappa = new Canvas();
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
    private Checkbox chkBox;
    private boolean exit = false;
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();
    private Tool tool = null;
    private CMB selectedCMB = null;
    private boolean deselectCMB = true;
    public enum Tool {
        DRAW, CLEAR;
    }

    public enum CMB {
        MOB, TILE, OBJ;
    }
    
    public GUIEditor() {

        
        main.setLayout(new BorderLayout());

        option = createOpzioni();
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
        
        mappa.setBackground(new Color(0xffffff));
        mappa.setPreferredSize(new Dimension(Game.GAME.getWindowWidth(), Game.GAME.getWindowHeight()));
        mappa.setMaximumSize(new Dimension(Game.GAME.getWindowWidth(), Game.GAME.getWindowHeight()));
        mappa.setMinimumSize(new Dimension(Game.GAME.getWindowWidth(), Game.GAME.getWindowHeight()));
        mappa.setVisible(true);
        MouseListenerCanvas list = new MouseListenerCanvas();
        mappa.addMouseListener(list);
        mappa.addMouseMotionListener(list);
        mappa.setBackground(new Color(0xffffff));
        
    }
    
    public void addPlayer() {
        ArrayList<String> options = new ArrayList<>();
        for (int i = 0; i < cmbMob.getItemCount(); i++) {
            options.add(cmbMob.getItemAt(i));
        }
        cmbMob.removeAllItems();
        cmbMob.addItem("Player");
        for (String s : options) {
            cmbMob.addItem(s);
        }
        cmbMob.setSelectedIndex(-1);
    }
    
    public void removePlayer() {
        cmbMob.removeItemAt(0);
        cmbMob.setSelectedIndex(-1);
    }
    
    public void RemoveFromCmbMob(int index) {
        cmbMob.remove(index);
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
    
    public boolean getDeselectCMB() {
        return this.deselectCMB;
    }
    
    public boolean setAllSelected () {
        return this.allSelected;
    }
    
    public void setSelectedCMB(CMB cmb) {
        this.selectedCMB = cmb;
        deselectCMB = false;
        if (selectedCMB.equals(CMB.MOB)) {
            setCmbItemsSelectedIndex(-1);
            setCmbTilesSelectedIndex(-1);
        } else if (selectedCMB.equals(CMB.TILE)) {
            setCmbItemsSelectedIndex(-1);
            setCmbMobsSelectedIndex(-1);
        } else {
            setCmbMobsSelectedIndex(-1);
            setCmbTilesSelectedIndex(-1);
        }
        deselectCMB = true;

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
    
    public void setCmbItemsSelectedIndex(final int index) {
        this.cmbObject.setSelectedIndex(index);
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
    
    public Canvas getCanvas() {
        return this.mappa;
    }
    
    public boolean getChkGridSelected() {
        return this.chkBox.getState();
    }

    public void setExit(boolean exit) {
        this.exit = exit;
    }
    
    public void deselect() {
        enableCmbMob(true);
        enableCmbObjects(true);
        enableCmbTile(true);
        setAllSelect(false);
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

        option.add(factory.createPanel(new GridLayout(2, 1), new JLabel("Luminosità"), lum));

        option.add(factory.createPanel(new GridLayout(2, 1), new JLabel("Velocità scorrimento"), sco));

        chkBox = new Checkbox("Griglia", false);

        option.add(chkBox);
        List<String> name = new ArrayList<>();
        TileImpl.getTiles().forEach(new Consumer<Tile>() {
            @Override
            public void accept(Tile t) {
                name.add(t.getName());
            }
        });
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Tiles:"),
                cmbTile = factory.createComboBox(name)));
        cmbTile.setActionCommand(cmbCommandTile);
        cmbTile.addActionListener(listener);
        name.clear();
        LevelImpl.MOBS.forEach(new Consumer<Mob>() {
            @Override
            public void accept(Mob t) {
               name.add(t.getName()); 
            }
        });
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Mobs:"),
                cmbMob = factory.createComboBox(name)));
        cmbMob.setActionCommand(cmbCommandMob);
        cmbMob.addActionListener(listener);
        name.clear();
        LevelImpl.ITEMS.forEach(new Consumer<Items>() {
            @Override
            public void accept(Items t) {
                name.add(t.getName());
            }
        });
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Items:"),
                cmbObject = factory.createComboBox(name)));
        cmbObject.setActionCommand(cmbCommandItem);
        cmbObject.addActionListener(listener);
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

    public void open () {
        JFrame frame = new JFrame();
        frame.pack();
        frame.addWindowListener(new WindowsListenerFrame());
        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(true);
        frame.setVisible(true);
        frame.add(main);
        frame.setSize(Game.GAME.getWindowWidth(), Game.GAME.getWindowHeight());
        mappa.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        System.out.println(canvas.getWidth() + " " +  canvas.getHeight());
    }
}
