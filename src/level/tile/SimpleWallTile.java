package level.tile;

import game.Game;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

public class SimpleWallTile extends WallTile {

    public SimpleWallTile(String name, int levelColor, Sprite[] sprites, Sprite[] topSprites) {
        super(name, levelColor, sprites, topSprites);
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        SpriteType s = getSprite(position);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprites()[s.ordinal()], luminosity, false, false);
        Game.getGame().getLevel().addWallCoordinate(position);
    }

    @Override
    public void renderTopSprite(final Vector2<Integer> position, final double luminosity) {
        SpriteType s = getTopSprite(position);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE,
                        position.getY() * TileImpl.TILE_SIZE
                                - (int) getTopSprites()[s.ordinal()].getDimension().getHeight()),
                getTopSprites()[s.ordinal()], luminosity, false, false);
    }

}
