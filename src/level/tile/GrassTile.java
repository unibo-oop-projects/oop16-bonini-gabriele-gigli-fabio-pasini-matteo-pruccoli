package level.tile;

import java.util.Optional;

import graphics.ScreenImpl;
import graphics.Sprite;
import graphics.SpriteImpl;
import level.Level;
import util.Vector2;
import util.Vector2Impl;

public class GrassTile extends TerrainTile {

    public GrassTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }
    
    public void render(final Vector2<Integer> position, final Level level, final Optional<Double> luminosity) {
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprite(position, level, SpriteImpl.GRASS_SPRITES, SpriteImpl.GRASS_TRANSITION_SPRITES,new Tile[]{TileImpl.WATER,TileImpl.SAND}, false), luminosity.get(),
                false);
    }

}
