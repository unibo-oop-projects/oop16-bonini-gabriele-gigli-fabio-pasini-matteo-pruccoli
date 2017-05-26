package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import menu.menu.Difficulty;
import menu.menu.Option;
import menu.model.ModelMenu;
import menu.model.ModelMenuImpl;

/**
 *Classe test per il menu.
 */
public class TestModelMenu {
    private final ModelMenu model = new ModelMenuImpl();

    /**
     * Testa la parte relativa alla gestione dei comandi e il loro indice.
     */
    @Test
    public void testModelMenuOption() {
        // imposto comandi a model
        model.addOption(Option.EDITOR);
        model.addOption(Option.START);
        model.addOption(Option.STATS);
        model.addOption(Option.DIFF);
        // Verifica che l'indice sia inizializzato a 0
        assertEquals(model.getIndex(), 0);
        model.setIndex(-1);
        // Verifica che dopo aver passato un indice negativo, il vecchio indice
        // rimanga immutato
        assertEquals(model.getIndex(), 0);
        model.setIndex(3);
        // Verifica che l'indice del model sia giuto
        assertEquals(model.getIndex(), 3);
        model.setIndex(model.getNumOption() + 1);
        // Verifica che dopo aver passato un indice maggiore al num di comandi,
        // l'indice rimanga invariato
        assertEquals(model.getIndex(), 3);
        assertEquals(model.getOption(2), Option.STATS);
        assertEquals(model.getOption(0), Option.EDITOR);
        //Verifica che il numero di comandi sia corretto
        assertEquals(model.getNumOption(), 4);
    }

    /**
     * Testa la parte relativa al settaggio della difficoltà.
     */
    @Test
    public void testDiff() {
        // verifico che la difficoltà sia inizializzata ad easy
        assertEquals(model.getDifficulty(), Difficulty.EASY);

        model.setDifficulty(Difficulty.HARD);
        assertEquals(model.getDifficulty(), Difficulty.HARD);
    }

    /**
     * Testa la parte relativa alla gestione della visualizzazione dei panel secondari.
     */
    @Test
    public void testShow() {
        /*
         * Verifico che lo stato di visualizzazione dei ocmnadi e delle
         * statistiche sia impostato a false
         */
        assertFalse(model.isShowCommand());
        assertFalse(model.isShowStats());
        model.setShowCommand(true);
        // Verifico che lo stato di visualizzazione comandi sia true
        assertTrue(model.isShowCommand());
        model.setShowStats(true);
        // Verifico che lo stato di visualizzazione comandi sia true
        assertTrue(model.isShowStats());
    }
}
