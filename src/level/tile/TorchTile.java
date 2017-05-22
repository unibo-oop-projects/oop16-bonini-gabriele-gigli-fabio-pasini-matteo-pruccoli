package level.tile;

import game.Game;
import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

public class TorchTile extends EmitterTile {

    private AnimatedSprite topSprite;

    public TorchTile(final String name, final int levelColor, final Sprite sprite, final int lightRadius,
            final AnimatedSprite topSprite) {
        super(name, levelColor, sprite, lightRadius);
        this.topSprite = topSprite;
        this.solid();
    }
    
    public void update() {
        topSprite.update();
    }

    public void render(final Vector2<Integer> position, final double luminosity) {
        if (luminosity > 1.0 || luminosity < 0.0) {
            throw new IllegalArgumentException("La luminosità deve essere compresa tra 0.0 e 1.0");
        }
        super.render(position, luminosity);
        Game.getGame().getLevel().addTorchCoordinate(position);
    }

    public void renderTopSprite(final Vector2<Integer> position) {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE,
                        position.getY() * TileImpl.TILE_SIZE - (int) topSprite.getSprite().getDimension().getHeight()), topSprite.getSprite(),
                        0.0, false, false);
    }

    public AnimatedSprite getTopSprite() {
        return topSprite;
    }

}
