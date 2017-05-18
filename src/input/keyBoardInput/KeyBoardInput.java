package input.keyBoardInput;

/**
 * Interfaccia di un keylistener per il game.
 */
public interface KeyBoardInput {

    /**
     * @return true se premuto w o frecia su 
     */
    boolean isPressedUp();

    /**
     * @return true se premuto s o freccia in basso
     */
    boolean isPressedDown();

    /**
     * @return true se premuto d o freccia dx
     */
    boolean isPressedLeft();

    /**
     * @return true se premuto a o freccia sx
     */
    boolean isPressedRight();

    /**
     * @return true se premuto esc
     */
    boolean isPressedEsc();

    /**
     * @return true se premuto spazio
     */
    boolean isPressedSpace();

    /**
     * @return true se premuto invio
     */
    boolean isPressedEnter();

    /**
     * resetta i valori a false.
     */
    void reset();

}
