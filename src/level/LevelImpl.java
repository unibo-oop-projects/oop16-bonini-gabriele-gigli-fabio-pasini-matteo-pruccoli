package level;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.imageio.ImageIO;

import entity.Entity;
import entity.Player;
import entity.items.BigPotion;
import entity.items.Chest;
import entity.items.Door;
import entity.items.Helm;
import entity.items.Item;
import entity.items.ItemImpl;
import entity.items.Key;
import entity.items.Potion;
//import entity.items.ItemImpl;
import entity.mob.Mob;
import entity.mob.MobImpl;
import entity.mob.enemy.Enemy;
import entity.particle.Particle;
import entity.projectile.Projectile;
import game.Game;
import graphics.AnimatedSprite;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.tile.EmitterTile;
import level.tile.Tile;
import level.tile.TileImpl;
import level.tile.WallTile;
import util.LightTile;
import util.Vector2;
import util.Vector2Impl;

public class LevelImpl implements Level {

    private Dimension dimension;
    private int[] tiles;
    private int[] mobsItems;
    private int time = 0;
    public static int brightness = 0;
    public static int maxBrightness = 210;
    private boolean day;
    private Player player;
    public List<Mob> mobs = new ArrayList<>();
    public List<Item> items = new ArrayList<>();
    private List<Vector2<Integer>> treeCoordinates = new ArrayList<>();
    private List<Vector2<Integer>> torchCoordinates = new ArrayList<>();
    private List<Projectile> projectiles = new ArrayList<>();
    private List<Particle> particles = new ArrayList<>();
    private List<Vector2<Integer>> sandSteps = new ArrayList<>();
    private List<Vector2<Integer>> wallCoordinatesUp = new ArrayList<>();
    private List<Vector2<Integer>> wallCoordinatesDown = new ArrayList<>();
    private List<Integer> sandStepsTimers = new ArrayList<>();
    private int playerXOffset;
    // CAMBIATO
    private AnimatedSprite animTorch = SpriteImpl.TORCHFLAME;
    private AnimatedSprite animBlueTorch = SpriteImpl.BLUETORCHFLAME;
    private int playerYOffset;
    private Vector2<Integer> playerPos;
    private boolean editor;
    private int maxRadius = 0;
    public static final MobImpl[] ENEMIES = new MobImpl[] { new Player(0xFF00FF7B, "Player"),
            new Enemy(0xFFFF0000, "Enemy") };
    public static final ItemImpl[] ITEMS = new ItemImpl[] { new Potion(0xFF7FEEFF, "Potion"),
            new Helm(0xFFC0C0C0, "Helm"), new Chest(0xFFDAD45E, "Chest"), new Door(0xFF854C30, "Door"),
            new BigPotion(0xFF60ECFF, "BigPotion"), new Key(0xFFFFE45E, "Key") };

    public static final Level LEVEL = new LevelImpl("/levels/level.png", "/levels/mobs-items/level.png");
    public static final int DAY_DURATION = 4;

    public LevelImpl(final String levelPath, final String mobsItemsPath) {
        BufferedImage image;
        BufferedImage image1;
        try {
            image = ImageIO.read(LevelImpl.class.getResource(levelPath));
            image1 = ImageIO.read(LevelImpl.class.getResource(mobsItemsPath));
            dimension = new Dimension(image.getWidth(), image.getHeight());
            tiles = new int[(int) (dimension.getWidth() * dimension.getHeight())];
            mobsItems = new int[(int) (dimension.getWidth() * dimension.getHeight())];
            image.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), tiles, 0,
                    (int) dimension.getWidth());
            image1.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), mobsItems, 0,
                    (int) dimension.getWidth());
        } catch (IOException e) {
            e.printStackTrace();
        }
        addMobs();
        Game.addPlayer(playerPos);
        editor = false;
        findMaxRadius();
    }

    public LevelImpl(final int[] tiles, final int[] mobsItems, final Dimension dimension) {
        this.tiles = tiles.clone();
        this.mobsItems = mobsItems.clone();
        this.dimension = new Dimension(dimension);
        addMobs();
        if (playerPos != null) {
            this.add(new Player(playerPos, null));
        }
        editor = true;
        findMaxRadius();
    }

    public void addMobs() {
        for (int i = 0; i < mobsItems.length; i++) {
            for (int i2 = 0; i2 < ENEMIES.length; i2++) {
                if (mobsItems[i] == ENEMIES[i2].levelColor) {
                    if (ENEMIES[i2] instanceof Player) {
                        playerPos = new Vector2Impl<Integer>((i % (int) dimension.getWidth()) * TileImpl.TILE_SIZE,
                                (i / (int) dimension.getWidth()) * TileImpl.TILE_SIZE);
                    } else {
                        try {
                            this.add(ENEMIES[i2].getClass().getConstructor(Vector2.class)
                                    .newInstance(new Vector2Impl<Integer>(
                                            (i % (int) dimension.getWidth()) * TileImpl.TILE_SIZE,
                                            (i / (int) dimension.getWidth()) * TileImpl.TILE_SIZE)));
                        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                                | InvocationTargetException | NoSuchMethodException | SecurityException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            for (int i2 = 0; i2 < ITEMS.length; i2++) {
                if (mobsItems[i] == ITEMS[i2].levelColor) {
                    try {
                        if (!(getTile(new Vector2Impl<Integer>((i % (int) dimension.getWidth()),
                                (i / (int) dimension.getWidth())))).isSolid()) {
                            this.add(ITEMS[i2].getClass().getConstructor(Vector2.class)
                                    .newInstance(new Vector2Impl<Integer>(
                                            (i % (int) dimension.getWidth()) * TileImpl.TILE_SIZE,
                                            (i / (int) dimension.getWidth()) * TileImpl.TILE_SIZE)));
                        }
                    } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                            | InvocationTargetException | NoSuchMethodException | SecurityException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public void findMaxRadius() {
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                Tile t = getTile(new Vector2Impl<Integer>(x, y));
                if (t instanceof EmitterTile) {
                    maxRadius = ((EmitterTile) t).getLightRadius() > maxRadius ? ((EmitterTile) t).getLightRadius()
                            : maxRadius;
                }
            }
        }
    }

    public Tile getTile(final Vector2<Integer> position) {
        if (position.getX() < 0 || position.getY() < 0 || position.getX() >= dimension.getWidth()
                || position.getY() >= dimension.getHeight()) {
            return TileImpl.VOID;
        }
        for (int i = 0; i < TileImpl.getTiles().size(); i++) {
            TileImpl tile = TileImpl.getTiles().get(i);
            if (tiles[position.getX() + position.getY() * (int) dimension.getWidth()] == tile.getLevelColor()) {
                return tile;
            }
        }

        return TileImpl.VOID;

    }

    public int getTile2(final Vector2<Integer> position, final Vector2<Integer> offset) {
        int x = position.getX() + offset.getX();
        int y = position.getY() + offset.getY();
        if (x < 0 || y < 0 || x >= dimension.getWidth() || y >= dimension.getHeight()) {
            return -1;
        }
        return tiles[x + y * (int) dimension.getWidth()];
    }

    public double getLightIntensity(final Vector2<Integer> position, final Mob m) {
        double radius, distance, light, lightIntensity = Double.MAX_VALUE;

        for (int i = 0; i < torchCoordinates.size(); i++) {
            Vector2<Integer> l = torchCoordinates.get(i);
            EmitterTile t = (EmitterTile) getTile(new Vector2Impl<Integer>(l.getX(), l.getY()));
            distance = Vector2Impl.getDistance(
                    new Vector2Impl<Integer>(l.getX() * TileImpl.TILE_SIZE + TileImpl.TILE_SIZE / 2,
                            l.getY() * TileImpl.TILE_SIZE),
                    new Vector2Impl<Integer>(
                            position.getX()
                                    + ((int) m.getSprite().getDimension().getWidth() / 2 - m.getRenderXOffset()),
                            position.getY()));
            radius = t.getLightRadius();
            if (distance <= (radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2)) {
                light = distance / ((radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2));
            } else {
                light = Double.MAX_VALUE;
            }
            if (light < lightIntensity) {
                lightIntensity = light;
            }
        }

        if (lightIntensity == Double.MAX_VALUE) {
            return -1;
        }
        return lightIntensity;
    }

    public void update(final int fixedLuminosity) {
        if (time++ >= Integer.MAX_VALUE - 1) {
            time = 0;
        }
        animTorch.update();
        animBlueTorch.update();

        if (time % DAY_DURATION == 0) {
            time(fixedLuminosity);
        }
        for (int i = 0; i < mobs.size(); i++) {
            mobs.get(i).update();
        }
        for (int i = 0; i < items.size(); i++) {
            items.get(i).update();
        }
        for (int i = 0; i < projectiles.size(); i++) {
            projectiles.get(i).update();
        }
        for (int i = 0; i < particles.size(); i++) {
            particles.get(i).update();
        }

        for (Tile t : TileImpl.getTiles()) {
            t.update();
        }
        remove();
        for (int i = 0; i < sandStepsTimers.size(); i++) {
            if (sandStepsTimers.get(i) == 0) {
                sandStepsTimers.remove(i);
                sandSteps.remove(i);
                i--;
            } else {
                sandStepsTimers.set(i, sandStepsTimers.get(i) - 1);
            }
        }
    }

    private void time(final int fixedLuminosity) {

        if (fixedLuminosity != -1) {
            brightness = fixedLuminosity;
        } else {

            if (brightness == 0) {
                day = true;
            }
            if (brightness == maxBrightness) {
                day = false;
            }
            if (day) {
                brightness++;
            } else {
                brightness--;
            }
        }
    }

    public void add(final Entity e) {
        e.init(this);
        if (e instanceof Projectile) {
            projectiles.add((Projectile) e);
        } else if (e instanceof Particle) {
            particles.add((Particle) e);
        } else if (e instanceof Mob) {
            if (e instanceof Player) {
                player = (Player) e;
            }
            mobs.add((MobImpl) e);
        } else {
            items.add((ItemImpl) e);
        }
    }

    private void remove() {
        for (int i = 0; i < mobs.size(); i++) {
            if (mobs.get(i).isRemoved()) {
                mobs.remove(i);
            }
        }
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).isRemoved()) {
                items.remove(i);
            }
        }
        for (int i = 0; i < projectiles.size(); i++) {
            if (projectiles.get(i).isRemoved()) {
                projectiles.remove(i);
            }
        }
        for (int i = 0; i < particles.size(); i++) {
            if (particles.get(i).isRemoved()) {
                particles.remove(i);
            }
        }
    }

    public List<Mob> getMobs(final Entity e, final int radius) {
        List<Mob> result = new ArrayList<>();
        for (int i = 0; i < mobs.size(); i++) {
            Mob m = mobs.get(i);
            if (m.equals(e)) {
                continue;
            }
            double distance = Vector2Impl.getDistance(m.getPosition(), e.getPosition());
            if (distance <= radius) {
                result.add(m);
            }
        }
        return result;
    }
    
    public List<Item> getItems(final Mob e, final int radius) {
        List<Item> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            Item m = items.get(i);
            if (m.equals(e)) {
                continue;
            }
            double distance = Vector2Impl.getDistance(m.getPosition(), e.getPosition());
            if (distance <= radius && m.isSolid()) {
                result.add(m);
            }
        }
        return result;
    }

    public void render(final Vector2<Integer> scroll) {
        if (scroll.getX() < 0
                || scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getWidth())
                || scroll.getY() < 0 || scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getHeight())) {
            if (scroll.getX() < 0) {
                playerXOffset = Game.getWindowWidth() / 2 + scroll.getX() * Game.SCALE;
                scroll.setX(0);
            }
            if (scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                    - ScreenImpl.getScreen().getDimension().getWidth())) {
                playerXOffset = Game.getWindowWidth() / 2
                        + (scroll.getX() - (((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                                - (int) ScreenImpl.getScreen().getDimension().getWidth())) * Game.SCALE;
                scroll.setX((((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                        - (int) ScreenImpl.getScreen().getDimension().getWidth()));
            }
            if (scroll.getY() < 0) {
                playerYOffset = Game.getWindowHeight() / 2 + scroll.getY() * Game.SCALE;
                scroll.setY(0);
            }
            if (scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                    - ScreenImpl.getScreen().getDimension().getHeight())) {
                playerYOffset = Game.getWindowHeight() / 2
                        + (scroll.getY() - (((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                                - (int) ScreenImpl.getScreen().getDimension().getHeight())) * Game.SCALE;
                scroll.setY((((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                        - (int) ScreenImpl.getScreen().getDimension().getHeight()));
            }
        } else {
            playerXOffset = Game.getWindowWidth() / 2;
            playerYOffset = Game.getWindowHeight() / 2;
        }

        ScreenImpl.getScreen().setOffset(scroll);

        int x0 = scroll.getX() / TileImpl.TILE_SIZE;
        int x1 = (scroll.getX() + (int) ScreenImpl.getScreen().getDimension().getWidth() + TileImpl.TILE_SIZE)
                / TileImpl.TILE_SIZE;
        int y0 = scroll.getY() / TileImpl.TILE_SIZE;
        int y1 = (scroll.getY() + (int) ScreenImpl.getScreen().getDimension().getHeight() + (TileImpl.TILE_SIZE * 3))
                / TileImpl.TILE_SIZE;

        Tile t;

        for (int y = y0; y < y1; y++) {
            for (int x = x0; x < x1; x++) {
                t = getTile(new Vector2Impl<Integer>(x, y));
                if (t.equals(TileImpl.TREE)) {
                    treeCoordinates.add(new Vector2Impl<Integer>(x, y));
                }
                if (t.equals(TileImpl.TORCH)) {
                    torchCoordinates.add(new Vector2Impl<Integer>(x, y));
                }
                if (t.equals(TileImpl.WALL1)) {
                    if (((WallTile) t).getTileOrientation(new Vector2Impl<Integer>(x, y),
                            this) == WallTile.Orientation.HORIZONTAL_UP) {
                        wallCoordinatesUp.add(new Vector2Impl<Integer>(x, y));
                    } else if (((WallTile) t).getTileOrientation(new Vector2Impl<Integer>(x, y),
                            this) == WallTile.Orientation.HORIZONTAL_DOWN) {
                        wallCoordinatesDown.add((new Vector2Impl<Integer>(x, y)));
                    }
                }
                if (!(t instanceof EmitterTile)) {
                    t.render(new Vector2Impl<Integer>(x, y), this, Optional.of(1.0));
                }
            }
        }

        for (int y = y0 - maxRadius; y < y1 + maxRadius; y++) {
            for (int x = x0 - maxRadius; x < x1 + maxRadius; x++) {
                t = getTile(new Vector2Impl<Integer>(x, y));
                if (t instanceof EmitterTile) {
                    ScreenImpl.getScreen().render(
                            new Vector2Impl<Integer>(x * TileImpl.TILE_SIZE, y * TileImpl.TILE_SIZE), t.getSprite(),
                            0.0, false);
                    t.render(new Vector2Impl<Integer>(x, y), this, Optional.empty());
                }
            }
        }

        for (int i = 0; i < particles.size(); i++) {
            particles.get(i).render();
        }
        for (int i = 0; i < items.size(); i++) {
            items.get(i).render();
        }
        for (int i = 0; i < mobs.size(); i++) {
            mobs.get(i).renderBodies(editor);
        }
        for (int i = 0; i < mobs.size(); i++) {
            mobs.get(i).renderHeads(editor);
        }
        for (int i = 0; i < projectiles.size(); i++) {
            projectiles.get(i).render();
        }

        for (Vector2<Integer> c : wallCoordinatesUp) {
            ScreenImpl.getScreen().render(
                    new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                            (c.getY() * TileImpl.TILE_SIZE)
                                    - (int) SpriteImpl.WALL_TOP_HORIZONTAL_UP.getDimension().getHeight()),
                    SpriteImpl.WALL_TOP_HORIZONTAL_UP, 1.0, false);
        }
        for (Vector2<Integer> c : wallCoordinatesDown) {
            ScreenImpl.getScreen().render(
                    new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                            (c.getY() * TileImpl.TILE_SIZE)
                                    - (int) SpriteImpl.WALL_TOP_HORIZONTAL_UP.getDimension().getHeight()),
                    SpriteImpl.WALL_TOP_HORIZONTAL_DOWN, 1.0, false);
        }

        for (Vector2<Integer> c : treeCoordinates) {
            // O TREETOP
            ScreenImpl.getScreen()
                    .render(new Vector2Impl<Integer>(
                            (c.getX() * TileImpl.TILE_SIZE) - (int) SpriteImpl.TREETOP2.getDimension().getWidth() / 4,
                            (c.getY() * TileImpl.TILE_SIZE) - (int) SpriteImpl.TREETOP2.getDimension().getHeight()),
                            SpriteImpl.TREETOP2, 1.0, false);
        }
        for (Vector2<Integer> c : torchCoordinates) {
            // TORCH: ScreenImpl.getScreen().render(new
            // Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE), (c.getY() *
            // TileImpl.TILE_SIZE) - 8), animTorch.getSprite(), 0.0, false);
            ScreenImpl.getScreen().render(
                    new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                            (c.getY() * TileImpl.TILE_SIZE)
                                    - (int) animBlueTorch.getSprite().getDimension().getHeight()),
                    animBlueTorch.getSprite(), 0.0, false);
        }
        if (player != null && player.getInput() != null) {
            ScreenImpl.getScreen().renderHud(player.getHealth(), player.getMaxHealth());
        }
        LightTile.lightTiles.clear();
        treeCoordinates.clear();
        torchCoordinates.clear();
        wallCoordinatesUp.clear();
        wallCoordinatesDown.clear();
    }

    public Player getPlayer() {
        return player;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public int getPlayerXOffset() {
        return playerXOffset;
    }

    public int getPlayerYOffset() {
        return playerYOffset;
    }

    public void addSandStep(Vector2<Integer> position) {
        sandSteps.add(position);
        sandStepsTimers.add(600);
    }

    public List<Vector2<Integer>> getSandSteps() {
        return new ArrayList<Vector2<Integer>>(sandSteps);
    }

    public void setTiles(final int[] tiles) {
        this.tiles = tiles;
    }

    public void setDamage(final int damage) {
        for (Mob m : mobs) {
            if (!(m instanceof Player)) {
                m.setDamage(damage);
            }
        }
    }

    public Dimension getDimension() {
        return dimension;
    }
}
