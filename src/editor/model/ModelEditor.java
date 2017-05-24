package editor.model;

import editor.GUIEditorImpl;
import editor.GUIEditorImpl.Tool;

public interface ModelEditor {
    void setAllSelected(final boolean allSelected);
    
    boolean getAllSelected();
    
    void setExit(final boolean exit);
    boolean getExit();
    
    void setUsingTool(GUIEditorImpl.Tool usingTool);
    Tool getUsingTool();
    
    void setModifiedAfterSave(boolean modifiedAfterSave);
    
    boolean getModifiedAfterSave();
    
    void setLumos(int lumos);
    int getLumos();
    
    void setVelocityScroll(int velocity);
    
    int getVelocityScroll();
    
    void setShoGrid(boolean show);
    
    boolean getShowGrid();
    
    void setDeselectCMB(boolean deselect);
    
    boolean getDeselectCMB();
}
