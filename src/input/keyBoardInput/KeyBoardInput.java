package input.keyBoardInput;

public interface KeyBoardInput {

    boolean isPressedUp();

    boolean isPressedDown();

    boolean isPressedLeft();

    boolean isPressedRight();

    boolean isPressedEsc();

    boolean isPressedSpace();

    boolean isPressedEnter();
    
    void reset();

}
