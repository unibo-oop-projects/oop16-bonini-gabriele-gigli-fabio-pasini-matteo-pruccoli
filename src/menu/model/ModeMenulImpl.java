package menu.model;

import menu.menu.Difficulty;

/**
 * Implementazione interfaccia Model.
 */
public class ModeMenulImpl implements ModelMenu {

    private int index;
    private boolean showCommand;
    private boolean showStats;
    private Difficulty diff;
    /**
     * Costrutore inizializza indice a 0 e setta a false le visualizzazioni.
     */
    public ModeMenulImpl() {
        this.setIndex(0);
        this.setShowCommand(false);
        this.setShowStats(false);
        this.setDifficulty(Difficulty.EASY);
    }

    @Override
    public int getIndex() {
        return this.index;
    }

    @Override
    public void setIndex(final int value) {
        this.index = value;
    }

    @Override
    public boolean isShowCommand() {
        return this.showCommand;
    }

    @Override
    public void setShowCommand(final boolean show) {
        this.showCommand = show;
    }

    @Override
    public boolean isShowStats() {
        return this.showStats;
    }

    @Override
    public void setShowStats(final boolean show) {
        this.showStats = show;
    }

    @Override
    public Difficulty getDifficulty() {
        return this.diff;
    }

    @Override
    public void setDifficulty(final Difficulty difficulty) {
        this.diff = difficulty;
    }
}