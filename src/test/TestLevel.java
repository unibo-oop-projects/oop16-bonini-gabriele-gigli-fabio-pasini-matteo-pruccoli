package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Dimension;
import java.util.Arrays;

import org.junit.Test;

import entity.Player;
import entity.mob.enemy.Enemy;
import level.Level;
import level.LevelImpl;
import level.tile.TileImpl;
import util.Vector2Impl;

/**
 * Classe per testare ModelEditor.
 */
public class TestLevel {

    private Level level;
    private int[] tiles;
    private int[] mobsItems;
    private Dimension dimension;

    /**
     * Testa la correttezza dei valori del model.
     */
    @Test
    public void testLevelStatus() {
        int n = 0;
        dimension = new Dimension(100, 100);
        tiles = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(tiles, TileImpl.getTiles().get(0).getLevelColor());
        mobsItems = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(mobsItems, LevelImpl.MOBS.get(1).getLevelColor());
        mobsItems[0] = LevelImpl.MOBS.get(0).getLevelColor();
        level = new LevelImpl(tiles, mobsItems, dimension, -1);
        assertEquals(level.getMobs().size(), (int) (dimension.getHeight() * dimension.getWidth())-1);
        assertEquals(level.getItems().size(), 0);
        for (boolean b : level.getSolidTiles()) {
            if (b) {
                n++;
            }
        }
        assertEquals(n, 0);
        for (int y = 0; y < level.getDimension().getHeight(); y++) {
            for (int x = 0; x < level.getDimension().getWidth(); x++) {
                assertEquals(level.getTile(new Vector2Impl<Integer>(x, y)), TileImpl.getTiles().get(0));
                assertTrue(level.getMobs().get(x + y * (int) level.getDimension().getWidth()) instanceof Enemy);
            }
        }
        mobsItems = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(mobsItems, LevelImpl.ITEMS.get(3).getLevelColor());
        level = new LevelImpl(tiles, mobsItems, dimension, -1);
        assertEquals(level.getItems().size(), (int) (dimension.getHeight() * dimension.getWidth()));
        assertEquals(level.getMobs().size(), 0);
        n = 0;
        for (boolean b : level.getSolidTiles()) {
            if (b) {
                n++;
            }
        }
        assertEquals(n, (int) (dimension.getHeight() * dimension.getWidth()));

    }
}
