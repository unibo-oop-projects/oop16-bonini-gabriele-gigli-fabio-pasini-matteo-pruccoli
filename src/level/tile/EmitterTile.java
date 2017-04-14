package level.tile;

import graphics.Sprite;

public class EmitterTile extends BasicTile {

    private int lightRadius;

    public EmitterTile(int levelColor, Sprite sprite, int lightRadius) {
        super(levelColor, sprite);
        this.emitter = true;
        this.solid = true;
    }

    public int getLightRadius() {
        return lightRadius;
    }
    
    public void render(int x, int y){
        
    }

}
