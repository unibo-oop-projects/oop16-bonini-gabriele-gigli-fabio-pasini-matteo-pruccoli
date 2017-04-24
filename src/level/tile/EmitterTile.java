package level.tile;

import graphics.ScreenImpl;
import graphics.Sprite;
import level.Level;
import util.LightTile;
import util.Vector2;
import util.Vector2Impl;

public class EmitterTile extends BasicTile {

    private int lightRadius;

    public EmitterTile(String name,int levelColor, Sprite sprite, int lightRadius) {
        super(levelColor, sprite);
        this.emitter = true;
        this.solid = true;
        this.lightRadius = lightRadius;
    }

    public int getLightRadius() {
        return lightRadius;
    }
    
    public void render(Vector2 position,Level level){
        LightTile l, l1;
        double maxDistance, distance, intensity;       
        maxDistance = lightRadius + (lightRadius / 2);
        for (int i = -lightRadius; i <= lightRadius; i++) {
            for (int i2 = -lightRadius; i2 <= lightRadius; i2++) {
                distance = Math.abs(i) + Math.abs(i2);
                if (distance <= maxDistance) {
                    l = new LightTile(position.getXInt() + i2, position.getYInt() + i, (distance / maxDistance) * 0.9);
                } else {
                    l = new LightTile(position.getXInt() + i2, position.getYInt() + i, 1);
                }
                if (LightTile.lightTiles.contains(l)) {
                    l1 = LightTile.lightTiles.get(LightTile.lightTiles.indexOf(l));
                    LightTile.lightTiles.remove(l1);
                    intensity = (1 - l.getIntensity()) + (1 - l1.getIntensity());
                    l1.setIntensity(1 - (intensity > 1 ? 1 : intensity));
                    LightTile.lightTiles.add(l1);
                } else {
                    LightTile.lightTiles.add(l);
                }
            }
        }
        for (LightTile c : LightTile.lightTiles) {
            ScreenImpl.getScreen().render((c.getXInt() * Tile.TILE_SIZE), (c.getYInt() * Tile.TILE_SIZE), level.getTile(new Vector2Impl(c.getX(), c.getY())).getSprite(), c.getIntensity(), false);
        }
    }

}

