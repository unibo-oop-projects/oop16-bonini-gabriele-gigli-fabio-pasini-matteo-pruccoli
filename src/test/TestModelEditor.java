package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import editor.model.ModelEditor;
import editor.model.ModelEditorImpl;
import editor.model.ModelEditorImpl.Tool;

/**
 * Classe per testare ModelEditor.
 */
public class TestModelEditor {

    private final ModelEditor model = ModelEditorImpl.getModelEditor();

    /**
     * Testa la correttezza dei valori del model.
     */
    @Test
    public void testModelStatus() {
        //Verifico correttezza valori di default
        assertFalse(model.isSelected());
        assertFalse(model.isDeselectCMB());
        assertFalse(model.isExit());
        model.setUsingTool(Tool.DRAW);
        assertEquals(model.getUsingTool(), Tool.DRAW);
        model.setAllSelected(true);
        assertTrue(model.isSelected());
    }
}
