package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class CaveWallTile extends WallTile {

    public CaveWallTile(String name, int levelColor, Sprite sprite, Sprite[] sprites, Sprite[] topSprites) {
        super(name, levelColor, sprite, sprites, topSprites);
    }

    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        SpriteTypeCave s = getSpriteCave(position, level);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprites()[s.ordinal()], luminosity.get(), false, false);
        level.addWallCoordinate(position);
    }

    public void renderTopSprite(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        TopSpriteTypeCave s = getSpriteCaveTop(position, level);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE,
                        position.getY() * TileImpl.TILE_SIZE
                                - (int) getTopSprites()[s.ordinal()].getDimension().getHeight()),
                getTopSprites()[s.ordinal()], luminosity.get(), false, false);
    }

}
