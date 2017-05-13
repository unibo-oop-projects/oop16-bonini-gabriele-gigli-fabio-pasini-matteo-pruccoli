package level.tile;

import graphics.AnimatedSprite;

public class AnimatedSwimmableTile extends AnimatedTile {

    public AnimatedSwimmableTile(final String name, final int levelColor, final AnimatedSprite sprite) {
        super(name, levelColor, sprite);
        this.swimmable = true;
    }

}
