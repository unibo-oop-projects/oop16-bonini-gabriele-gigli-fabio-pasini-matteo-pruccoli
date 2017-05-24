package editor;

import static editor.listener.ActionListenerMenuItem.listener;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSlider;

import editor.guiEditor.GUIFactoryEditor;
import editor.guiEditor.GUIFactoryEditorImpl;
import editor.listener.MouseListenerCanvas;
import editor.listener.MouseListenerFrame;
import editor.listener.WindowsListenerFrame;
import entity.items.Items;
import entity.mob.Mob;
import game.Game;
import level.LevelImpl;
import level.tile.Tile;
import level.tile.TileImpl;

public class GUIEditorImpl implements GUIEditor {

    public static GUIEditorImpl EDITOR = new GUIEditorImpl();
    public static final String MENU_COMMAND_NEW = "New";
    public static final String MENU_COMMAND_LOAD = "Load";
    public static final String MENU_COMMAND_SAVE = "Save";
    public static final String MENU_COMMAND_UNDO = "Undo";
    public static final String MENU_COMMAND_REDO = "Redo";
    public static final String MENU_COMMAND_SELECT_ALL = "Select all";
    public static final String RDB_COMMAND_CLEAR = "Clear";
    public static final String RDB_COMMAND_DRAW = "Draw";
    public static final String CMB_COMMAND_MOB = "cmbMob";
    public static final String CMB_COMMAND_ITEM = "cmbItem";
    public static final String CMB_COMMAND_TILE = "cmbTile";

    private JPanel option;
    private Canvas mappa;
    private JPanel main;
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

    private JSlider scrollVelocity;
    private JSlider lum;
    private JComboBox<String> cmbTile;
    private JComboBox<String> cmbMob;
    private JComboBox<String> cmbObject;
    private JCheckBox chkBox;
    private boolean exit = false;
    private GUIFactoryEditor factory;
    private Tool tool = null;
    private CMB selectedCMB = null;
    private boolean deselectCMB = true;
    private JFrame frame;
    private boolean modifiedAfterSave = false;
    
    public enum Tool {
        DRAW, CLEAR;
    }

    public enum CMB {
        MOB, TILE, OBJ;
    }

    public GUIEditorImpl() {

    }

    @Override
    public void setModifiedAfterSave(final boolean modified) {
        this.modifiedAfterSave = modified;
    }
    @Override
    public void setAllSelected(final boolean selected) {
        this.allSelected = selected;
    }

    @Override
    public void setSelectedCMB(final CMB cmb) {
        this.selectedCMB = cmb;
        deselectCMB = false;
        switch (cmb) {
        case MOB:
            setCmbSelectedIndex(CMB.OBJ, -1);
            setCmbSelectedIndex(CMB.TILE, -1);
            break;
        case TILE:
            setCmbSelectedIndex(CMB.OBJ, -1);
            setCmbSelectedIndex(CMB.MOB, -1);
            break;
        case OBJ:
            setCmbSelectedIndex(CMB.MOB, -1);
            setCmbSelectedIndex(CMB.TILE, -1);
            break;
        default:
            break;

        }
        deselectCMB = true;

    }

    @Override
    public void setUsigTool(final Tool usingTool) {
        this.tool = usingTool;
    }

    @Override
    public void setCmbSelectedIndex(final CMB cmb, final int index) {
        switch (cmb) {
        case MOB:
            this.cmbMob.setSelectedIndex(index);
            break;
        case OBJ:
            this.cmbObject.setSelectedIndex(index);
            break;
        case TILE:
            this.cmbTile.setSelectedIndex(index);
            break;
        default:
            break;
        }
    }

    @Override
    public void setAllSelect(final boolean selected) {
        this.allSelected = selected;
    }

    @Override
    public void setExit(final boolean exit) {
        this.exit = exit;
    }

    @Override
    public void deselect() {
        enableCmb(CMB.MOB, true);
        enableCmb(CMB.OBJ, true);
        enableCmb(CMB.TILE, true);
        setAllSelect(false);
    }

    @Override
    public void enableRdbTool(final Tool tool, final boolean enable) {
        switch (tool) {
        case DRAW:
            this.draw.setEnabled(enable);
            break;
        case CLEAR:
            this.clear.setEnabled(enable);
            break;
        default:
            break;
        }
    }
    
    @Override
    public void selectRDBTool (final Tool tool, final boolean enable) {
        switch (tool) {
        case DRAW:
            this.draw.setSelected(enable);
            break;
        case CLEAR:
            this.clear.setSelected(enable);
            break;
        default:
            break;
        }
    }

    @Override
    public void enableMenuItemNew(final boolean enable) {
        menuItemNew.setEnabled(enable);

    }

    @Override
    public void enablemenuItemSave(final boolean enable) {
        menuItemSave.setEnabled(enable);

    }

    @Override
    public void enableMenuItemLoad(final boolean enable) {
        menuItemLoad.setEnabled(enable);

    }

    @Override
    public void enableMenuItemUndo(final boolean enable) {
        menuItemUndo.setEnabled(enable);

    }

    @Override
    public void enableMenuItemRedo(final boolean enable) {
        menuItemRedo.setEnabled(enable);

    }

    @Override
    public void enableMenuItemSelectAll(final boolean enable) {
        menuItemSelectAll.setEnabled(enable);
    }

    @Override
    public void enableCmb(final CMB cmb, final boolean enable) {
        switch (cmb) {
        case OBJ:
            cmbObject.setEnabled(enable);
            break;
        case TILE:
            cmbTile.setEnabled(enable);
            break;
        case MOB:
            cmbMob.setEnabled(enable);
        default:
            break;
        }
    }

    @Override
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

    @Override
    public void removePlayer() {
        cmbMob.removeItemAt(0);
        cmbMob.setSelectedIndex(-1);
    }

    @Override
    public void RemoveFromCmb(final CMB cmb, final int index) {
        switch (cmb) {
        case MOB:
            cmbMob.remove(index);
            break;
        case TILE:
            cmbTile.remove(index);
            break;
        case OBJ:
            cmbObject.remove(index);
            break;
        default:
            break;
        }
    }

    @Override
    public boolean getModifiedAfterSave(){
        return this.modifiedAfterSave;
    }
    @Override
    public int getCmbIndex(final CMB cmb) {
        switch (cmb) {
        case MOB:
            return this.cmbMob.getSelectedIndex();
        case OBJ:
            return this.cmbObject.getSelectedIndex();
        case TILE:
            return this.cmbTile.getSelectedIndex();
        default:
            return -1;
        }
    }

    @Override
    public boolean getAllSelected() {
        return this.allSelected;
    }

    @Override
    public CMB getSelectedcmbType() {
        return selectedCMB;
    }

    @Override
    public int getLuminosity() {
        return this.lum.getValue();
    }

    @Override
    public int getScrollVelocity() {
        return this.scrollVelocity.getValue();
    }

    @Override
    public Tool getUsignTool() {
        return this.tool;
    }

    @Override
    public boolean getDeselectCMB() {
        return this.deselectCMB;
    }

    @Override
    public boolean getExit() {
        return this.exit;
    }

    @Override
    public void DisposeFrame() {
        frame.dispose();
    }

    @Override
    public Canvas getCanvas() {
        return this.mappa;
    }

    @Override
    public boolean getChkGridSelected() {
        return this.chkBox.isSelected();
    }

    @Override
    public void open() {

        frame = new JFrame();
        factory = new GUIFactoryEditorImpl();
        mappa = new Canvas();
        main = new JPanel();
        frame.addWindowListener(new WindowsListenerFrame());
        frame.addMouseListener(new MouseListenerFrame());
        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(false);
        frame.setVisible(true);
        main.setLayout(new BorderLayout());
        option = createOpzioni();
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
        mappa.setPreferredSize(new Dimension(Game.getGame().getWindowWidth(), Game.getGame().getWindowHeight()));
        mappa.setVisible(true);
        MouseListenerCanvas list = new MouseListenerCanvas();
        mappa.addMouseListener(list);
        mappa.addMouseMotionListener(list);
        tool = Tool.DRAW;
        frame.add(main);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

    public void save(final boolean exit) {
        if (EditorImpl.EDITOR.getLevel().getPlayer() == null) {
            JOptionPane.showMessageDialog(null, "Nel livello non è presente un player, inseriscilo prima di continuare",
                    "Errore di salvataggio", JOptionPane.WARNING_MESSAGE);
                    this.setExit(false);
        } else {
            JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
            int input = j.showSaveDialog(null);
            if (input == JFileChooser.APPROVE_OPTION) {
                EditorImpl.EDITOR.save(j.getSelectedFile());
                if(exit){
                    this.setExit(true);
                }
            }
            this.modifiedAfterSave = false;
        }
    }

    private JMenuBar createJMenuBar() {

        file = setFile();

        edit = setEdit();

        menuTool = setTool();

        return factory.createJMenuBar(file, edit, menuTool);
    }

    private JPanel createOpzioni() {
        JPanel option = new JPanel(new GridLayout(6, 1));
        lum = factory.createJSlider(0, 21, 21);
        scrollVelocity = factory.createJSlider(2, 10, 5);

        option.add(factory.createPanel(new GridLayout(2, 1), new JLabel("Luminosità"), lum));

        option.add(factory.createPanel(new GridLayout(2, 1), new JLabel("Velocità scorrimento"), scrollVelocity));

        chkBox = new JCheckBox("Griglia", false);

        option.add(chkBox);
        List<String> name = new ArrayList<>();
        TileImpl.getTiles().forEach(new Consumer<Tile>() {
            @Override
            public void accept(final Tile t) {
                name.add(t.getName());
            }
        });
        cmbTile = factory.createComboBox(name);
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Tiles:"), cmbTile));
        cmbTile.setActionCommand(CMB_COMMAND_TILE);
        cmbTile.addActionListener(listener);
        cmbTile.setEnabled(false);
        name.clear();
        LevelImpl.MOBS.forEach(new Consumer<Mob>() {
            @Override
            public void accept(final Mob t) {
                name.add(t.getName());
            }
        });
        cmbMob = factory.createComboBox(name);
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Mobs:"), cmbMob));
        cmbMob.setActionCommand(CMB_COMMAND_MOB);
        cmbMob.addActionListener(listener);
        cmbMob.setEnabled(false);
        name.clear();
        LevelImpl.ITEMS.forEach(new Consumer<Items>() {
            @Override
            public void accept(final Items t) {
                name.add(t.getName());
            }
        });
        cmbObject = factory.createComboBox(name);
        option.add(factory.createPanel(new FlowLayout(), new JLabel("Items:"), cmbObject));
        cmbObject.setActionCommand(CMB_COMMAND_ITEM);
        cmbObject.addActionListener(listener);
        cmbObject.setEnabled(false);
        return option;
    }

    private JMenu setFile() {
        menuItemNew = new JMenuItem(MENU_COMMAND_NEW);
        menuItemLoad = new JMenuItem(MENU_COMMAND_LOAD);
        menuItemSave = new JMenuItem(MENU_COMMAND_SAVE);
        menuItemNew.setActionCommand(MENU_COMMAND_NEW);
        menuItemLoad.setActionCommand(MENU_COMMAND_LOAD);
        menuItemSave.setActionCommand(MENU_COMMAND_SAVE);
        menuItemNew.addActionListener(listener);
        menuItemLoad.addActionListener(listener);
        menuItemSave.addActionListener(listener);
        menuItemSave.setEnabled(false);
        return factory.createJMenu("File", menuItemNew, menuItemLoad, menuItemSave);

    }

    private JMenu setEdit() {
        menuItemUndo = new JMenuItem(MENU_COMMAND_UNDO);
        menuItemRedo = new JMenuItem(MENU_COMMAND_REDO);
        menuItemSelectAll = new JMenuItem(MENU_COMMAND_SELECT_ALL);
        menuItemUndo.setActionCommand(MENU_COMMAND_UNDO);
        menuItemRedo.setActionCommand(MENU_COMMAND_REDO);
        menuItemSelectAll.setActionCommand(MENU_COMMAND_SELECT_ALL);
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
        draw.setSelected(true);
        clear = new JRadioButtonMenuItem("Clear");
        draw.setActionCommand(RDB_COMMAND_DRAW);
        clear.setActionCommand(RDB_COMMAND_CLEAR);
        draw.addActionListener(listener);
        clear.addActionListener(listener);
        group.add(clear);
        clear.setEnabled(false);
        group.add(draw);
        draw.setEnabled(false);
        return factory.createJMenu("Tools", draw, clear);
    }

    @Override
    public void reset() {
        allSelected = false;
        exit = false;
        tool = Tool.DRAW;
        deselectCMB = true;
        this.setModifiedAfterSave(false);
    }

}
