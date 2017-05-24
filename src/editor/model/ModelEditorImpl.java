package editor.model;

import editor.GUIEditorImpl;
import editor.GUIEditorImpl.Tool;

public class ModelEditorImpl implements ModelEditor {
    private boolean allSelected = false;
    private boolean exit = false;
    private Tool tool = null;
    private boolean modifiedAfterSave = false;
    
    public static ModelEditorImpl model = new ModelEditorImpl();
    
    public void setAllSelected(final boolean allSelected) {
        this.allSelected = allSelected;
    }
    
    public boolean getAllSelected() {
        return this.allSelected;
    }
    
    public void setExit(final boolean exit) {
        this.exit = exit;
    }
    
    public boolean getExit() {
        return this.exit; 
    }
    
    public void setUsingTool(GUIEditorImpl.Tool usingTool) {
        this.tool = usingTool;
    }
    
    public Tool getUsingTool() {
        return this.tool;
    }
    
    public void setModifiedAfterSave(boolean modifiedAfterSave) {
        this.modifiedAfterSave = modifiedAfterSave;
    }
    
    public boolean getModifiedAfterSave() {
        return this.modifiedAfterSave;
    }
}
