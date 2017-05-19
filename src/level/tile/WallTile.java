package level.tile;

import game.Game;
import graphics.Sprite;
import level.Level;
import util.Vector2;

/** Classe WallTile. */
public abstract class WallTile extends BasicSolidTile {

    private Sprite[] sprites;
    private Sprite[] topSprites;

    public enum SpriteType {
        HORIZONTAL, VERTICAL;
    }

    public enum TopSpriteType {
        VERTICAL, ANGLE_UP, ANGLE_DOWN;
    }

    public enum SpriteTypeCave {
        HORIZONTAL, VERTICAL, ANGLE_UP_RIGHT, ANGLE_UP_LEFT, ANGLE_DOWN_RIGHT, ANGLE_DOWN_LEFT, ANGLE_DOWN_RIGHT1, ANGLE_DOWN_LEFT1, HORIZONTAL1;
    }

    public enum TopSpriteTypeCave {
        HORIZONTAL, VERTICAL, ANGLE_UP_RIGHT, ANGLE_UP_LEFT, ANGLE_DOWN_RIGHT, ANGLE_DOWN_LEFT;
    }

    /**
     * Crea una WallTile a partire da un nome , una sprite ed un colore
     * associato alla tile.
     * 
     * @param name
     *            Nome della tile.
     * @param levelColor
     *            Colore associato alla tile.
     * @param sprite
     *            Sprite associata alla tile.
     * @param sprites
     *            Sprites che la tile può renderizzare.
     */
    public WallTile(final String name, final int levelColor, final Sprite[] sprites,
            final Sprite[] topSprites) {
        super(name, levelColor, null);
        this.sprites = sprites;
        this.topSprites = topSprites;
    }

    public abstract void renderTopSprite(final Vector2<Integer> position,
            final double luminosity);

    /**
     * Trova l'orientamento della tile guardando le tile adiacenti.
     * 
     * @param position
     *            Posizione della Tile.
     * @param level
     *            Livello a cui appartiene la tile.
     * @return Orientamento della tile.
     */

    public SpriteTypeCave getSpriteCave(final Vector2<Integer> position) {
        Level level=Game.getGame().getLevel();
        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == getLevelColor();
        boolean left = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) == getLevelColor();
        boolean right = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) == getLevelColor();
        boolean down1 = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == TileImpl.VOID.getLevelColor();
        boolean left1 = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) == TileImpl.VOID.getLevelColor();
        boolean right1 = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) == TileImpl.VOID.getLevelColor();
        if (up && down) {
            return SpriteTypeCave.VERTICAL;
        }
        if (down1 && left1) {
            return SpriteTypeCave.ANGLE_DOWN_LEFT1;
        }
        if (up && right) {
            return SpriteTypeCave.ANGLE_DOWN_LEFT;
        }
        if (down1 && right1) {
            return SpriteTypeCave.ANGLE_DOWN_RIGHT1;
        }
        if (up && left) {
            return SpriteTypeCave.ANGLE_DOWN_RIGHT;
        }
        if (down1) {
            return SpriteTypeCave.HORIZONTAL1;
        }
        if (right && left) {
            return SpriteTypeCave.HORIZONTAL;
        }
        if (down && right) {
            return SpriteTypeCave.ANGLE_UP_LEFT;
        }
        if (down && left) {
            return SpriteTypeCave.ANGLE_UP_RIGHT;
        }
        if (!right || !left) {
            return SpriteTypeCave.HORIZONTAL;
        }
        if (!up || !down) {
            return SpriteTypeCave.VERTICAL;
        }
        return null;

    }

    public TopSpriteTypeCave getSpriteCaveTop(final Vector2<Integer> position) {
        Level level=Game.getGame().getLevel();
        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == getLevelColor();
        boolean left = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) == getLevelColor();
        boolean right = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) == getLevelColor();
        if (up && down) {
            return TopSpriteTypeCave.VERTICAL;
        }
        if (right && left) {
            return TopSpriteTypeCave.HORIZONTAL;
        }
        if (up && right) {
            return TopSpriteTypeCave.ANGLE_DOWN_LEFT;
        }
        if (up && left) {
            return TopSpriteTypeCave.ANGLE_DOWN_RIGHT;
        }
        if (down && right) {
            return TopSpriteTypeCave.ANGLE_UP_LEFT;
        }
        if (down && left) {
            return TopSpriteTypeCave.ANGLE_UP_RIGHT;
        }
        if (!right || !left) {
            return TopSpriteTypeCave.HORIZONTAL;
        }
        if (!up || !down) {
            return TopSpriteTypeCave.VERTICAL;
        }
        return null;
    }

    public SpriteType getSprite(final Vector2<Integer> position) {
        Level level=Game.getGame().getLevel();
        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == getLevelColor();
        if (up && down) {
            return SpriteType.VERTICAL;
        }
        return SpriteType.HORIZONTAL;
    }

    public TopSpriteType getTopSprite(final Vector2<Integer> position) {
        Level level=Game.getGame().getLevel();
        boolean up = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.N.ordinal())) == getLevelColor();
        boolean down = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.S.ordinal())) == getLevelColor();
        boolean left = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.W.ordinal())) == getLevelColor();
        boolean right = level.getTile2(position,
                TerrainTile.CARDINAL_VECTORS.get(TerrainTile.Cardinal.E.ordinal())) == getLevelColor();
        if (up && down) {
            return TopSpriteType.VERTICAL;
        }
        if ((down && right) || (down && left)) {
            return TopSpriteType.ANGLE_UP;
        }
        return TopSpriteType.ANGLE_DOWN;
    }

    /**
     * Ritorna le sprites che la tile può renderizzare.
     * 
     * @return Array di sprites renderizzabli dalla tile.
     */
    public Sprite[] getSprites() {
        return sprites;
    }

    public Sprite[] getTopSprites() {
        return topSprites;
    }

}
