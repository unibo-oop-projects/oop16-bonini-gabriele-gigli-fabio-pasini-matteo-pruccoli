package entity.items;

import graphics.SpriteImpl;
import sound.SoundImpl;
import util.Vector2;
import util.Vector2Impl;

public class Helm extends ItemImpl {
//DA CAMBIARE HITBOX ,,è 16x8 non 8x8
	
	
    public Helm(final Vector2<Integer> position) {
      super(position, -1, null);
        sprite = SpriteImpl.HELM;
    }

    public Helm(final int levelColor,final String name) {
        super(new Vector2Impl<Integer>(0,0), levelColor, name);
        sprite = SpriteImpl.HELM;
    }

    public void update() {
        if (level.getPlayer() != null) {
      if (level.getPlayer().getPosition().getX() > position.getX() - 8 && level.getPlayer().getPosition().getX() < position.getX() + 8 && level.getPlayer().getPosition().getY() > position.getY() - 8 && level.getPlayer().getPosition().getY() < position.getY() + 8) {
                level.getPlayer().setAnimations(SpriteImpl.PLAYER2_ANIMATIONS);
                level.getPlayer().setSkin(2);
    	  		// DAMAGE ++
                //SUPERPROJECTILE = REDSUPER PROJ
    	  
    	  		level.getPlayer().setHealth(level.getPlayer().getMaxHealth());
                setRemove();
                SoundImpl.potion.play(false);
            }
        }
    }
}

