package level.tile;

import graphics.Sprite;
import level.Level;
import util.Vector2;

public class TerrainTile extends BasicTile {

    public TerrainTile(final String name, final int levelColor, final Sprite sprite) {
        super(name, levelColor, sprite);
    }

    public Sprite getSprite(final Vector2<Integer> position, final Level level, final Sprite[] sprites,
            final Sprite[][] transitionSprites, Tile[] transitionTile, final boolean sand) {

        for (int i = 0; i < transitionSprites.length; i++) {
            sprite = getSpriteFromPosition(position, level, transitionTile[i], transitionSprites[i]);
            if (sprite != null) {
                return sprite;
            }
        }
        if (sprites.length == 1) {
            sprite = sprites[0];
        } else {
            if (position.getX() % 2 == 0 && position.getY() % 2 == 0) {
                if (sand && level.getSandSteps().contains(position)) {
                    sprite = sprites[4];
                } else {
                    sprite = sprites[0];
                }
            } else if (position.getX() % 2 == 1 && position.getY() % 2 == 0) {
                if (sand && level.getSandSteps().contains(position)) {
                    sprite = sprites[5];
                } else {
                    sprite = sprites[1];
                }

            } else if (position.getX() % 2 == 0 && position.getY() % 2 == 1) {
                if (sand && level.getSandSteps().contains(position)) {
                    sprite = sprites[6];
                } else {
                    sprite = sprites[2];
                }

            } else if (position.getX() % 2 == 1 && position.getY() % 2 == 1) {
                if (sand && level.getSandSteps().contains(position)) {
                    sprite = sprites[7];
                } else {
                    sprite = sprites[3];
                }
            }
        }
        return sprite;
    }

    public Sprite getSpriteFromPosition(final Vector2<Integer> position, final Level level, final Tile tile,
            final Sprite[] sprites) {
        if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()
                || level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
            if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.E.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.W.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.S.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.SE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.S.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.N.ordinal())) == tile.getLevelColor()) {
                if (level.getTile2(position, cardinalVectors.get(Cardinal.W.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NW.ordinal()];
                    return sprite;
                }
                if (level.getTile2(position, cardinalVectors.get(Cardinal.E.ordinal())) == tile.getLevelColor()) {
                    sprite = sprites[Cardinal.NE.ordinal()];
                    return sprite;
                }
                sprite = sprites[Cardinal.N.ordinal()];
                return sprite;
            }
        } else {
            if (level.getTile2(position, cardinalVectors.get(Cardinal.SE.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.NE.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NE1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.SW.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.SW1.ordinal()];
                return sprite;
            }
            if (level.getTile2(position, cardinalVectors.get(Cardinal.NW.ordinal())) == tile.getLevelColor()) {
                sprite = sprites[Cardinal.NW1.ordinal()];
                return sprite;
            }
        }
        return null;
    }

}
