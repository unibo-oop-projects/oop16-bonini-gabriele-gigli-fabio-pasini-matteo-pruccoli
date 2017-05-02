package level.tile;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import level.Level;
import util.Vector2;

public class AnimatedTile extends BasicTile {

    private AnimatedSprite AnimSprite;

    public AnimatedTile(String name,int levelColor, AnimatedSprite sprite) {
        super(name,levelColor, sprite);
        AnimSprite = sprite;
    }

    public void update() {
        AnimSprite.update();
    }

    public void render(Vector2<Integer> position,Level level) {
        sprite = AnimSprite.getSprite();
        ScreenImpl.getScreen().render(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE, this.sprite, 1.0,false);
    }

}
