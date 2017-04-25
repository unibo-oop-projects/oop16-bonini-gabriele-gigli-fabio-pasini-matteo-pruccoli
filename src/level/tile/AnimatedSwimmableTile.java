package level.tile;

import graphics.AnimatedSprite;

public class AnimatedSwimmableTile extends AnimatedTile {

    public AnimatedSwimmableTile(String name,int levelColor, AnimatedSprite sprite) {
        super(name,levelColor, sprite);
        this.swimmable = true;
    }

}
