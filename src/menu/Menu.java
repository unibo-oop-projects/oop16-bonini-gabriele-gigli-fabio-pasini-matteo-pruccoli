package menu;

import game.Game;
import input.Keyboard;
public class Menu {
    
    protected Game game;
    protected Keyboard input;

    public void init(final Game game,final Keyboard input) {
        this.input = input;
        this.game = game;
    }

    public void update() {
    }

    public void render() {
    }

}
