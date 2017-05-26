package menu.model;

import java.util.ArrayList;

import menu.menu.Difficulty;
import menu.menu.Option;

/**
 * Implementazione interfaccia Model.
 */
public class ModelMenuImpl implements ModelMenu {

    private int index;
    private boolean showCommand;
    private boolean showStats;
    private Difficulty diff;
    private ArrayList<Option> optionEnum = new ArrayList<>();
    /**
     * Costrutore inizializza indice a 0 e setta a false le visualizzazioni.
     */
    public ModelMenuImpl() {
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
        if (value >= 0 && value <= this.getNumOption()) {
            this.index = value;
        }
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

    @Override
    public Option getOption(final int index) {
        if (index < optionEnum.size()) {
            return optionEnum.get(index);
        } else {
            return null;
        }
    }

    @Override
    public void addOption(final Option newOption) {
        this.optionEnum.add(newOption);
    }

    @Override
    public int getNumOption() {
        return this.optionEnum.size();
    }
}