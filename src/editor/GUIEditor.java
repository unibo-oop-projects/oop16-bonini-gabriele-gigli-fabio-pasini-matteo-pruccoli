package editor;

import java.awt.Canvas;

import editor.GUIEditorImpl.CMB;
import editor.GUIEditorImpl.Tool;

public interface GUIEditor {

    void addPlayer();

    void removePlayer();

    void RemoveFromCmb(CMB cmb, int index);

    int getCmbIndex(CMB cmb);

    CMB getSelectedcmbType();

    int getLuminosity();

    void setSelectedCMB(CMB cmb);

    int getScrollVelocity();

    boolean getDeselectCMB();

    void setCmbSelectedIndex(CMB cmb, int index);

    void enableRdbTool(Tool tool, boolean enable);

    void enableMenuItemNew(boolean enable);

    void enablemenuItemSave(boolean enable);

    void enableMenuItemLoad(boolean enable);

    void enableMenuItemUndo(boolean enable);

    void enableMenuItemRedo(boolean enable);

    void enableMenuItemSelectAll(boolean enable);

    void enableCmb(CMB cmb, boolean enable);

    Canvas getCanvas();

    boolean getChkGridSelected();

    void deselect();

    void open();

    void DisposeFrame();

    void reset();
    
    void selectRDBTool (Tool tool, boolean enable);

}
