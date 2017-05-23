package menu.model;

/**
 * Implementazione interfaccia Model.
 */
public class ModelImpl implements Model {

    private int index;
    private boolean showCommand;
    private boolean showStats;

    /**
     * Costrutore inizializza indice a 0 e setta a false le visualizzazioni.
     */
    public ModelImpl() {
        this.setIndex(0);
        this.setShowCommand(false);
        this.setShowStats(false);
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

}