package entity.items;

import java.awt.Rectangle;

import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.tile.TileImpl;
import util.Vector2;
import util.Vector2Impl;

public class Door extends ItemImpl {

    public Door(final Vector2<Integer> position) {
        super(position, true);
        sprite = SpriteImpl.DOOR;
        hitbox = new Rectangle(position.getX(), position.getY(), 16, 7);
    }

    public Door(final int levelColor, final String name) {
        super(levelColor, name);
    }

    public void update() {
        if (level.getPlayer() != null) {
            if (level.getPlayer().getGotKey()) {
                solid = false;
                if (mobCollision(new Vector2Impl<Integer>(0, 0), false) == level.getPlayer()) {

                    if (level.getPlayer().getGotKey()) {
                        SpriteImpl.DOOR.update(); //non va
                        
                    	//setRemove();
                        
                    }
                    // SoundImpl.potion.play(false);
                }
            }
        }
    }
    
    public void render() {
        ScreenImpl.getScreen()
                .render(new Vector2Impl<Integer>(position.getX(),
                        position.getY() - (int) sprite.getDimension().getHeight() + TileImpl.TILE_SIZE), this.sprite,
                        1.0, false, false);
    }
}
