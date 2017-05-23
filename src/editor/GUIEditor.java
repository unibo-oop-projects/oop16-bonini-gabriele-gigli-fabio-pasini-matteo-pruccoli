package editor;

import java.awt.Canvas;

import editor.GUIEditorImpl.CMB;
import editor.GUIEditorImpl.Tool;

public interface GUIEditor {

    void addPlayer();

    void removePlayer();

    void RemoveFromCmb(CMB cmb, int index);

    int getCmbIndex(CMB cmb);

    boolean getAllSelected();

    CMB getSelectedcmbType();

    int getLuminosity();

    Tool getUsignTool();

    void setAllSelected(boolean selected);

    void setSelectedCMB(CMB cmb);

    int getScrollVelocity();

    boolean getDeselectCMB();

    void setUsigTool(Tool usingTool);

    void setCmbSelectedIndex(CMB cmb, int index);

    void setAllSelect(boolean selected);

    void enableRdbTool(Tool tool, boolean enable);

    void enableMenuItemNew(boolean enable);

    void enablemenuItemSave(boolean enable);

    void enableMenuItemLoad(boolean enable);

    void enableMenuItemUndo(boolean enable);

    void enableMenuItemRedo(boolean enable);

    void enableMenuItemSelectAll(boolean enable);

    void enableCmb(CMB cmb, boolean enable);

    boolean getExit();

    Canvas getCanvas();

    boolean getChkGridSelected();

    void setExit(boolean exit);

    void deselect();

    void open();

    void DisposeFrame();

    void reset();
    
    void selectRDBTool (Tool tool, boolean enable);
    
    void setModifiedAfterSave(boolean modified);
    
    boolean getModifiedAfterSave();
}
