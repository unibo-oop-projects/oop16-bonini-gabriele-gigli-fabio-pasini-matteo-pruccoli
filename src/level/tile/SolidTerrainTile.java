package level.tile;

import graphics.Sprite;

/** Classe SolidTerrainTile. */
public class SolidTerrainTile extends TerrainTile {

    public SolidTerrainTile(final String name, final int levelColor, final Sprite[] sprites,
            final Sprite[][] transitionSprites, final Tile[] transitionTiles) {
        super(name, levelColor, sprites, transitionSprites, transitionTiles);
        setSolid(true);
    }

}
