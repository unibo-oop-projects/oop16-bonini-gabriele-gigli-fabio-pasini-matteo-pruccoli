package level.tile;

import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import level.Level;

public class AnimatedTile extends BasicTile {

    private AnimatedSprite AnimSprite;

    public AnimatedTile(String name,int levelColor, AnimatedSprite sprite) {
        super(name,levelColor, sprite);
        AnimSprite = sprite;
    }

    public void update() {
        AnimSprite.update();
    }

    public void render(int x, int y,Level level) {
        sprite = AnimSprite.getSprite();
        ScreenImpl.getScreen().render(x * Tile.TILE_SIZE, y * Tile.TILE_SIZE, this.sprite, 1.0,false);
    }

}
