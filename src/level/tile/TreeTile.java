package level.tile;

import game.Game;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

public class TreeTile extends TileImpl {
    private Sprite topSprite;

    public TreeTile(final String name, final int levelColor, final Sprite sprite, final Sprite topSprite) {
        super(name, levelColor, sprite);
        this.topSprite = topSprite;
        this.solid();
    }

    public void render(final Vector2<Integer> position, final double luminosity) {
        if (luminosity > 1.0 || luminosity < 0.0) {
            throw new IllegalArgumentException("La luminosità deve essere compresa tra 0.0 e 1.0");
        }
        super.render(position, luminosity);
        Game.getGame().getLevel().addTreeCoordinate(position);
    }

    public void renderTopSprite(final Vector2<Integer> position) {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(
                        position.getX() * TileImpl.TILE_SIZE - (int) topSprite.getDimension().getWidth() / 4,
                        position.getY() * TileImpl.TILE_SIZE - (int) topSprite.getDimension().getHeight()), topSprite,
                        1.0, false, false);
    }

    public Sprite getTopSprite() {
        return topSprite;
    }
}
