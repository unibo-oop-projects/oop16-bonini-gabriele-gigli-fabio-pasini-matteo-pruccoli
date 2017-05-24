package editor;
import static editor.GUIEditorImpl.GUI_EDITOR;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import editor.GUIEditorImpl.CMB;
import editor.GUIEditorImpl.Tool;
import editor.guiEditor.GUIFactoryEditor;
import editor.guiEditor.GUIFactoryEditorImpl;
import editor.listener.ActionListenerMenuItem;
import editor.listener.MouseListenerCanvas;
import editor.listener.MouseListenerFrame;
import editor.listener.WindowsListenerFrame;
import editor.model.ModelEditorImpl;
import entity.items.Items;
import entity.mob.Mob;
import game.Game;
import level.LevelImpl;
import level.tile.Tile;
import level.tile.TileImpl;

public class GUIEditorImpl implements GUIEditor {

    public static GUIEditorImpl GUI_EDITOR = new GUIEditorImpl();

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
    private Canvas mappa = new Canvas();
    private JPanel main = new JPanel();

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
    private GUIFactoryEditor factory = new GUIFactoryEditorImpl();;
    private CMB selectedCMB = null;
    private JFrame frame = new JFrame();
    private ActionListener actionListener = new ActionListenerMenuItem();

    public enum Tool {
        DRAW, CLEAR;
    }

    public enum CMB {
        MOB, TILE, OBJ;
    }

    public GUIEditorImpl() {

    }
    
    @Override
    public void open() {
        
        frame.setJMenuBar(createJMenuBar());
        frame.setResizable(false);
        frame.setVisible(true);
        this.addComponentsToFrame();
        MouseListenerCanvas list = new MouseListenerCanvas();
        mappa.addMouseListener(list);
        mappa.addMouseMotionListener(list);
        ModelEditorImpl.model.setUsingTool(Tool.DRAW);
        frame.add(main);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        ModelEditorImpl.model.setLumos(lum.getValue());
        ModelEditorImpl.model.setVelocityScroll(scrollVelocity.getValue());
        this.setMyListener();
    }

    @Override
    public void setSelectedCMB(final CMB cmb) {
        this.selectedCMB = cmb;
        ModelEditorImpl.model.setDeselectCMB(false);
        switch (cmb) {
        case TILE:
            this.setCmbIndex(CMB.OBJ, -1);
            this.setCmbIndex(CMB.MOB, -1);
            break;
        case MOB:
            this.setCmbIndex(CMB.TILE, -1);
            this.setCmbIndex(CMB.OBJ, -1);
            break;
        case OBJ:
            this.setCmbIndex(CMB.TILE, -1);
            this.setCmbIndex(CMB.MOB, -1);
            break;
        }
        ModelEditorImpl.model.setDeselectCMB(true);

    }
    
    @Override
    public void setCmbIndex(final CMB cmb, final int index) {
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
    public void deselect() {
        enableCmb(CMB.MOB, true);
        enableCmb(CMB.OBJ, true);
        enableCmb(CMB.TILE, true);
        ModelEditorImpl.model.setAllSelected(false);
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
            ModelEditorImpl.model.setUsingTool(Tool.DRAW);
            break;
        case CLEAR:
            this.clear.setSelected(enable);
            ModelEditorImpl.model.setUsingTool(Tool.CLEAR);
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
        setCmbIndex(CMB.MOB, -1);
    }

    @Override
    public void removePlayer() {
        cmbMob.removeItemAt(0);
        setCmbIndex(CMB.MOB, -1);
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
    public void DisposeFrame() {
        frame.dispose();
    }

    @Override
    public Canvas getCanvas() {
        return this.mappa;
    }

 

    public void save(final boolean exit) {
        if (EditorImpl.EDITOR.getLevel().getPlayer() == null) {
            JOptionPane.showMessageDialog(null, "Nel livello non è presente un player, inseriscilo prima di continuare",
                    "Errore di salvataggio", JOptionPane.WARNING_MESSAGE);
                    ModelEditorImpl.model.setExit(false);
        } else {
            JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
            int input = j.showSaveDialog(null);
            if (input == JFileChooser.APPROVE_OPTION) {
                EditorImpl.EDITOR.save(j.getSelectedFile());
                if(exit){
                    ModelEditorImpl.model.setExit(true);
                }
            }
            ModelEditorImpl.model.setModifiedAfterSave(false);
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
        lum.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                JSlider lum = (JSlider) e.getSource();
                ModelEditorImpl.model.setLumos(lum.getValue());
            }
        });
        scrollVelocity.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                JSlider vel = (JSlider) e.getSource();
                ModelEditorImpl.model.setVelocityScroll(vel.getValue());
            }
        });
        
        chkBox = new JCheckBox("Griglia", false);
        chkBox.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                JCheckBox c = (JCheckBox) e.getSource();
                ModelEditorImpl.model.setShoGrid(c.isSelected());
            }
        });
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
        group.add(clear);
        clear.setEnabled(false);
        group.add(draw);
        draw.setEnabled(false);
        return factory.createJMenu("Tools", draw, clear);
    }

    @Override
    public void reset() {
        ModelEditorImpl.model.setAllSelected(false);
        ModelEditorImpl.model.setExit(false);
        ModelEditorImpl.model.setUsingTool(Tool.DRAW);
        ModelEditorImpl.model.setDeselectCMB(true);
        ModelEditorImpl.model.setModifiedAfterSave(false);
    }

    private void setMyListener() {
        frame.addWindowListener(new WindowsListenerFrame());
        frame.addMouseListener(new MouseListenerFrame());
        menuItemUndo.addActionListener(actionListener);
        menuItemRedo.addActionListener(actionListener);
        menuItemSelectAll.addActionListener(actionListener);
        draw.addActionListener(actionListener);
        clear.addActionListener(actionListener);
        menuItemNew.addActionListener(actionListener);
        menuItemLoad.addActionListener(actionListener);
        menuItemSave.addActionListener(actionListener);
        cmbMob.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ModelEditorImpl.model.getDeselectCMB()) {
                    setSelectedCMB(CMB.MOB);
                    GUI_EDITOR.setDraw();
                    ModelEditorImpl.model.setSelectedCMB(CMB.MOB);
                }
            }
        });
        cmbObject.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ModelEditorImpl.model.getDeselectCMB()) {
                    setSelectedCMB(CMB.OBJ);
                    GUI_EDITOR.setDraw();
                    ModelEditorImpl.model.setSelectedCMB(CMB.OBJ);
                }

            }
        });
        cmbTile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (ModelEditorImpl.model.getDeselectCMB()) {
                    setSelectedCMB(CMB.TILE);
                    GUI_EDITOR.setDraw();
                    ModelEditorImpl.model.setSelectedCMB(CMB.TILE);
                }
            }
        });
    }

    private void addComponentsToFrame() {
        main.setLayout(new BorderLayout());
        option = createOpzioni();
        mappa.setPreferredSize(new Dimension(Game.getGame().getWindowWidth(), Game.getGame().getWindowHeight()));
        mappa.setVisible(true);
        main.add(option, BorderLayout.WEST);
        main.add(mappa, BorderLayout.EAST);
    }

    public void setDraw() {
    if (GUI_EDITOR.getCmbIndex(CMB.OBJ) == -1 && GUI_EDITOR.getCmbIndex(CMB.TILE) == -1 && GUI_EDITOR.getCmbIndex(CMB.MOB) == -1) {
        ModelEditorImpl.model.setUsingTool(Tool.CLEAR);
    } else {
        ModelEditorImpl.model.setUsingTool(Tool.DRAW);
        GUI_EDITOR.enableRdbTool(Tool.DRAW, true);
        GUI_EDITOR.selectRDBTool(Tool.DRAW, true);
    }
    }
}
