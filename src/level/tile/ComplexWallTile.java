package level.tile;

import game.Game;
import graphics.ScreenImpl;
import graphics.Sprite;
import util.Vector2;
import util.Vector2Impl;

/** Classe ComplexWallTile. */
public class ComplexWallTile extends WallTile {

    /**
     * Costruttore per creare una tile dato un nome, il colore associato , un
     * array di sprites ed un array di ssprites superiori.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprites
     *            Array di sprites renderizzabili dalla tile.
     * @param topSprites
     *            Array di sprites superiori renderizzabili dalla tile.
     */
    public ComplexWallTile(final String name, final int levelColor, final Sprite[] sprites, final Sprite[] topSprites) {
        super(name, levelColor, sprites, topSprites);
    }

    @Override
    public void render(final Vector2<Integer> position, final double luminosity) {
        if (luminosity > 1.0 || luminosity < 0.0) {
            throw new IllegalArgumentException("La luminosità deve essere compresa tra 0.0 e 1.0");
        }
        final SpriteType s = getSpriteComplex(position);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE, position.getY() * TileImpl.TILE_SIZE),
                getSprites()[s.ordinal()], luminosity, false, false);
        Game.getGame().getLevel().addWallCoordinate(position);
    }

    @Override
    public void renderTopSprite(final Vector2<Integer> position) {
        final SpriteType s = getTopSprite(position);
        ScreenImpl.getScreen().render(
                new Vector2Impl<Integer>(position.getX() * TileImpl.TILE_SIZE,
                        position.getY() * TileImpl.TILE_SIZE
                                - (int) getTopSprites()[s.ordinal()].getDimension().getHeight()),
                getTopSprites()[s.ordinal()], 1.0, false, false);
    }

}
