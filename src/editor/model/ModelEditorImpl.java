package editor.model;

import editor.GUIEditorImpl;
import editor.GUIEditorImpl.CMB;
import editor.GUIEditorImpl.Tool;

public class ModelEditorImpl implements ModelEditor {
    private boolean allSelected = false;
    private boolean exit = false;
    private Tool tool = null;
    private boolean modifiedAfterSave = false;
    private int scrollVelocity = 0;
    private int lumos = 0;
    private boolean showGrid = false;
    private boolean deselectCMB = true;
    private CMB selectedCMB = null;
    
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
    
    public void setLumos(int lumos) {
        this.lumos = lumos;
    }
    public int getLumos() {
        return this.lumos;
    }
    
    public void setVelocityScroll(int velocity) {
        this.scrollVelocity = velocity;
    }
    
    public int getVelocityScroll() {
        return this.scrollVelocity;
    }
    
    public void setShoGrid(boolean show) {
        this.showGrid = show;
    }
    
    public boolean getShowGrid() {
        return this.showGrid;
    }
    
    public void setDeselectCMB(boolean deselect) {
        this.deselectCMB = deselect;
    }
    
    public boolean getDeselectCMB() {
        return this.deselectCMB;
    }
    
    public void setSelectedCMB(CMB cmb) {
        this.selectedCMB = cmb;
    }
    
    public CMB getSelectedCMB() {
        return this.selectedCMB;
    }
}
