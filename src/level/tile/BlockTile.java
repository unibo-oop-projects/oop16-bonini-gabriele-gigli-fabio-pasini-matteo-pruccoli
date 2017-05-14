package level.tile;

import graphics.Sprite;
import level.Level;
import util.Vector2;

public class BlockTile extends BasicTile {

    public BlockTile(String name, int levelColor, Sprite sprite) {
        super(name, levelColor, sprite);
    }

    public Sprite getSprite(final Vector2<Integer> position, final Level level, final Sprite[] sprites,
            final Sprite sprite) {

        boolean up = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.N.ordinal())) != getLevelColor();
        boolean down = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.S.ordinal())) != getLevelColor();
        boolean left = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.W.ordinal())) != getLevelColor();
        boolean right = level.getTile2(position,
                TileImpl.cardinalVectors.get(TileImpl.Cardinal.E.ordinal())) != getLevelColor();

        if (up && left) {
            this.sprite = sprites[TileImpl.Cardinal.NW.ordinal()];
        } else if (up && right) {
            this.sprite = sprites[TileImpl.Cardinal.NE.ordinal()];
        } else if (down && left) {
            this.sprite = sprites[TileImpl.Cardinal.SW.ordinal()];
        } else if (down && right) {
            this.sprite = sprites[TileImpl.Cardinal.SE.ordinal()];
        } else if (up) {
            this.sprite = sprites[TileImpl.Cardinal.N.ordinal()];
        } else if (down) {
            this.sprite = sprites[TileImpl.Cardinal.S.ordinal()];
        } else if (left) {
            this.sprite = sprites[TileImpl.Cardinal.W.ordinal()];
        } else if (right) {
            this.sprite = sprites[TileImpl.Cardinal.E.ordinal()];
        } else {
            this.sprite = sprite;
        }
        return this.sprite;
    }

}
