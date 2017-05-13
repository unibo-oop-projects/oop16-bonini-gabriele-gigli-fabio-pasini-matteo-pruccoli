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
            return sprite;
        } else {
            if (position.getX() % 2 == 0 && position.getY() % 2 == 0) {
                if (sand) {
                    if (level.getSandSteps().contains(position)) {
                        sprite = sprites[4];
                    } else {
                        sprite = sprites[0];
                    }
                } else {
                    sprite = sprites[0];
                }
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 0) {
                if (sand) {
                    if (level.getSandSteps().contains(position)) {
                        sprite = sprites[5];
                    } else {
                        sprite = sprites[1];
                    }
                } else {
                    sprite = sprites[1];
                }
                return sprite;
            }
            if (position.getX() % 2 == 0 && position.getY() % 2 == 1) {
                if (sand) {
                    if (level.getSandSteps().contains(position)) {
                        sprite = sprites[6];
                    } else {
                        sprite = sprites[2];
                    }
                } else {
                    sprite = sprites[2];
                }
                return sprite;
            }
            if (position.getX() % 2 == 1 && position.getY() % 2 == 1) {
                if (sand) {
                    if (level.getSandSteps().contains(position)) {
                        sprite = sprites[7];
                    } else {
                        sprite = sprites[3];
                    }
                } else {
                    sprite = sprites[3];
                }
                return sprite;
            }
        }
        return sprite;
    }

}
