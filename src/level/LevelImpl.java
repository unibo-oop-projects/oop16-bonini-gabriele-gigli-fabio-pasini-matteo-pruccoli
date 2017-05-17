package level;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import javax.imageio.ImageIO;

import entity.Entity;
import entity.Player;
import entity.items.BigPotion;
import entity.items.Door;
import entity.items.GoldChest;
import entity.items.Helm;
import entity.items.Items;
import entity.items.ItemImpl;
import entity.items.Key;
import entity.items.Potion;
import entity.mob.Mob;
import entity.mob.MobImpl;
import entity.mob.enemy.Enemy;
import entity.particle.Particle;
import entity.projectile.Projectile;
import game.Game;
import graphics.ScreenImpl;
import graphics.SpriteImpl;
import level.tile.EmitterTile;
import level.tile.Tile;
import level.tile.TileImpl;
import level.tile.WallTile;
import util.LightTile;
import util.Vector2;
import util.Vector2Impl;

/** Classe Level. */

public class LevelImpl implements Level {

    private Dimension dimension;
    private int[] tiles;
    private int[] mobsItems;
    private int time = 0;
    private static int brightness = 0;
    private static final int MAX_BRIGHTNESS = 210;
    private static final int STEP_VANISH_TIME = 80;
    private boolean day;
    private Player player;
    private List<Mob> mobs = new ArrayList<>();
    private List<Items> items = new ArrayList<>();
    private List<Vector2<Integer>> treeCoordinates = new ArrayList<>();
    private List<Vector2<Integer>> torchCoordinates = new ArrayList<>();
    private List<Projectile> projectiles = new ArrayList<>();
    private List<Particle> particles = new ArrayList<>();
    private List<Vector2<Integer>> sandSteps = new ArrayList<>();
    private List<Vector2<Integer>> wallCoordinatesUp = new ArrayList<>();
    private List<Vector2<Integer>> wallCoordinatesDown = new ArrayList<>();
    private List<Integer> sandStepsTimers = new ArrayList<>();
    private Vector2<Integer> playerOffset = new Vector2Impl<Integer>(0, 0);
    private Vector2<Integer> playerPos;
    private boolean editor;
    private int maxRadius = 0;
    /** Array contenente tutti i possibili Mobs aggiungibili al livello. */
    public static final List<Mob> MOBS = Arrays.asList(new Player(0xFF00FF7B, "Player"),
            new Enemy(0xFFFF0000, "Enemy"));
    /** Array contenente tutti i possibili Oggetti aggiungibili al livello. */
    public static final List<Items> ITEMS = Arrays.asList(new Potion(0xFF7FEEFF, "Potion"),
            new BigPotion(0xFF60ECFF, "BigPotion"), new Helm(0xFFC0C0C0, "Helm"),
            /* new Ammo(0xFFDAD45E, "Ammo") *//*
                                               * new BigAmmo(0xFFDAD45E,
                                               * "BigAmmo")
                                               */ new GoldChest(0xFFDAD45E, "GoldChest"), new Door(0xFF854C30, "Door"),
            new Key(0xFFFFE45E, "Key"));

    /*
     * private Level LEVEL = new LevelImpl("/levels/level.png",
     * "/levels/mobs-items/level.png"); private Level PIT_LEVEL = new
     * LevelImpl("/levels/pitLevel.png", "/levels/mobs-items/pitLevel.png");
     */

    private static final int DAY_DURATION = 4;

    public enum Level {
        MAIN("/levels/level.png", "/levels/mobs-items/level.png"), PIT("/levels/pitLevel.png",
                "/levels/mobs-items/pitLevel.png");

        private String levelPath;
        private String mobsItemsPath;

        Level(final String levelPath, final String mobsItemsPath) {
            this.levelPath = levelPath;
            this.mobsItemsPath = mobsItemsPath;
        }

        public String getlevelPath() {
            return levelPath;
        }

        public String getmobsItemsPath() {
            return mobsItemsPath;
        }
    }

    /**
     * Costruttore utilizzto per creare un livello a partire da due file png,
     * uno per le tiles e l'altro per gli items/mobs.
     * 
     * @param levelPath
     *            Percorso del file png in cui i colori sono assiciato alle
     *            tiles.
     * @param mobsItemsPath
     *            Percorso del file png in cui i colori sono assiciato ad
     *            oggetti/mobs.
     * 
     */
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
        editor = false;
        findMaxRadius();
    }

    /**
     * Costruttore utilizzato per creare un file a partire da un array di
     * integer contenete i colori che verranno poi associati a tiles,un array di
     * integer contenete i colori che verranno poi associati ad oggetti(mobs e
     * le dimensioni del livello da creare in tiles.
     * 
     * @param tiles
     *            Array contenete i colori delle tiles.
     * @param mobsItems
     *            Array contenete i colori degli oggetti/mobs.
     * @param dimension
     *            Dimensioni de livello da creare.
     */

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

    @Override
    public void addMobs() {
        for (int i = 0; i < mobsItems.length; i++) {
            for (int i2 = 0; i2 < MOBS.size(); i2++) {
                if (mobsItems[i] == MOBS.get(i2).getLevelColor()) {
                    if (MOBS.get(i2) instanceof Player) {
                        playerPos = new Vector2Impl<Integer>((i % (int) dimension.getWidth()) * TileImpl.TILE_SIZE,
                                (i / (int) dimension.getWidth()) * TileImpl.TILE_SIZE);
                    } else {
                        try {
                            this.add(MOBS.get(i2).getClass().getConstructor(Vector2.class)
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
            for (int i2 = 0; i2 < ITEMS.size(); i2++) {
                if (mobsItems[i] == ITEMS.get(i2).getLevelColor()) {
                    try {
                        if (!(getTile(new Vector2Impl<Integer>((i % (int) dimension.getWidth()),
                                (i / (int) dimension.getWidth())))).isSolid()) {
                            this.add(ITEMS.get(i2).getClass().getConstructor(Vector2.class)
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

    @Override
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

    @Override
    public Tile getTile(final Vector2<Integer> position) {
        if (position.getX() < 0 || position.getY() < 0 || position.getX() >= dimension.getWidth()
                || position.getY() >= dimension.getHeight()) {
            return TileImpl.VOID;
        }
        for (int i = 0; i < TileImpl.getTiles().size(); i++) {
            Tile tile = TileImpl.getTiles().get(i);
            if (tiles[position.getX() + position.getY() * (int) dimension.getWidth()] == tile.getLevelColor()) {
                return tile;
            }
        }

        return TileImpl.VOID;

    }

    @Override
    public int getTile2(final Vector2<Integer> position, final Vector2<Integer> offset) {
        int x = position.getX() + offset.getX();
        int y = position.getY() + offset.getY();
        if (x < 0 || y < 0 || x >= dimension.getWidth() || y >= dimension.getHeight()) {
            return -1;
        }
        return tiles[x + y * (int) dimension.getWidth()];
    }

    @Override
    public double getLightIntensity(final Mob m) {
        double radius, distance, light, lightIntensity = Double.MAX_VALUE;

        for (int i = 0; i < torchCoordinates.size(); i++) {
            Vector2<Integer> l = torchCoordinates.get(i);
            EmitterTile t = (EmitterTile) getTile(new Vector2Impl<Integer>(l.getX(), l.getY()));
            distance = Vector2Impl.getDistance(
                    new Vector2Impl<Integer>(l.getX() * TileImpl.TILE_SIZE + TileImpl.TILE_SIZE / 2,
                            l.getY() * TileImpl.TILE_SIZE),
                    new Vector2Impl<Integer>(
                            m.getPosition().getX()
                                    + ((int) m.getSprite().getDimension().getWidth() / 2 - m.getRenderXOffset()),
                            m.getPosition().getY()));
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

    @Override
    public void update(final int fixedLuminosity) {
        if (time++ >= Integer.MAX_VALUE - 1) {
            time = 0;
        }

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
            if (brightness == MAX_BRIGHTNESS) {
                day = false;
            }
            if (day) {
                brightness++;
            } else {
                brightness--;
            }
        }
    }

    @Override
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

    @Override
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

    @Override
    public List<Items> getItems(final Mob e, final int radius) {
        List<Items> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            Items m = items.get(i);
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

    @Override
    public void render(final Vector2<Integer> scroll) {
        if (scroll.getX() < 0
                || scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getWidth())
                || scroll.getY() < 0 || scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getHeight())) {
            if (scroll.getX() < 0) {
                playerOffset.setX(Game.GAME.getWindowWidth() / 2 + scroll.getX() * Game.SCALE);
                scroll.setX(0);
            }
            if (scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                    - ScreenImpl.getScreen().getDimension().getWidth())) {
                playerOffset.setX(
                        Game.GAME.getWindowWidth() / 2 + (scroll.getX() - (((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                                - (int) ScreenImpl.getScreen().getDimension().getWidth())) * Game.SCALE);
                scroll.setX((((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                        - (int) ScreenImpl.getScreen().getDimension().getWidth()));
            }
            if (scroll.getY() < 0) {
                playerOffset.setY(Game.GAME.getWindowHeight() / 2 + scroll.getY() * Game.SCALE);
                scroll.setY(0);
            }
            if (scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                    - ScreenImpl.getScreen().getDimension().getHeight())) {
                playerOffset.setX(Game.GAME.getWindowHeight() / 2
                        + (scroll.getY() - (((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                                - (int) ScreenImpl.getScreen().getDimension().getHeight())) * Game.SCALE);
                scroll.setY((((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                        - (int) ScreenImpl.getScreen().getDimension().getHeight()));
            }
        } else {
            playerOffset.set(Game.GAME.getWindowWidth() / 2, Game.GAME.getWindowHeight() / 2);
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
                if (t.equals(TileImpl.TREE) || t.equals(TileImpl.TREE1)) {
                    treeCoordinates.add(new Vector2Impl<Integer>(x, y));
                }
                if (t.equals(TileImpl.TORCH) || t.equals(TileImpl.BLUE_TORCH)) {
                    torchCoordinates.add(new Vector2Impl<Integer>(x, y));
                }
                if (t instanceof WallTile) {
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
                            0.0, false, false);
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
            ScreenImpl
                    .getScreen().render(
                            new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                                    (c.getY() * TileImpl.TILE_SIZE) - (int) ((WallTile) getTile(c))
                                            .getSprites()[WallTile.Orientation.HORIZONTAL_UP.ordinal()].getDimension()
                                                    .getHeight()),
                            ((WallTile) getTile(c)).getSprites()[WallTile.Orientation.HORIZONTAL_UP.ordinal()], 1.0,
                            false, false);
        }
        for (Vector2<Integer> c : wallCoordinatesDown) {
            ScreenImpl
                    .getScreen().render(
                            new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                                    (c.getY() * TileImpl.TILE_SIZE) - (int) ((WallTile) getTile(c))
                                            .getSprites()[WallTile.Orientation.HORIZONTAL_DOWN.ordinal()].getDimension()
                                                    .getHeight()),
                            ((WallTile) getTile(c)).getSprites()[WallTile.Orientation.HORIZONTAL_DOWN.ordinal()], 1.0,
                            false, false);
        }

        for (Vector2<Integer> c : treeCoordinates) {
            if (getTile(c).equals(TileImpl.TREE)) {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(
                                (c.getX() * TileImpl.TILE_SIZE)
                                        - (int) SpriteImpl.TREETOP.getDimension().getWidth() / 4,
                                (c.getY() * TileImpl.TILE_SIZE) - (int) SpriteImpl.TREETOP.getDimension().getHeight()),
                        SpriteImpl.TREETOP, 1.0, false, false);
            } else {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>(
                                (c.getX() * TileImpl.TILE_SIZE)
                                        - (int) SpriteImpl.TREETOP2.getDimension().getWidth() / 4,
                                (c.getY() * TileImpl.TILE_SIZE) - (int) SpriteImpl.TREETOP2.getDimension().getHeight()),
                        SpriteImpl.TREETOP2, 1.0, false, false);
            }
        }
        for (Vector2<Integer> c : torchCoordinates) {
            if (getTile(c).equals(TileImpl.TORCH)) {
                ScreenImpl.getScreen().render(
                        new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                                (c.getY() * TileImpl.TILE_SIZE)
                                        - (int) SpriteImpl.TORCHFLAME.getSprite().getDimension().getHeight()),
                        SpriteImpl.TORCHFLAME.getSprite(), 0.0, false, false);
            } else {
                ScreenImpl
                        .getScreen().render(
                                new Vector2Impl<Integer>((c.getX() * TileImpl.TILE_SIZE),
                                        (c.getY() * TileImpl.TILE_SIZE) - (int) SpriteImpl.BLUETORCHFLAME.getSprite()
                                                .getDimension().getHeight()),
                                SpriteImpl.BLUETORCHFLAME.getSprite(), 0.0, false, false);
            }
        }
        if (player != null && player.getInput() != null) {
            ScreenImpl.getScreen().renderHud(player.getHealth(), player.getMaxHealth());
        }
        LightTile.getLightTiles().clear();
        treeCoordinates.clear();
        torchCoordinates.clear();
        wallCoordinatesUp.clear();
        wallCoordinatesDown.clear();
        // torchSprites.clear();
    }

    @Override
    public Player getPlayer() {
        return player;
    }

    @Override
    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    @Override
    public Vector2<Integer> getPlayerOffset() {
        return playerOffset;
    }

    @Override
    public void addSandStep(final Vector2<Integer> position) {
        sandSteps.add(position);
        sandStepsTimers.add(STEP_VANISH_TIME);
    }

    @Override
    public List<Vector2<Integer>> getSandSteps() {
        return new ArrayList<Vector2<Integer>>(sandSteps);
    }

    @Override
    public void setTiles(final int[] tiles) {
        this.tiles = tiles;
    }

    @Override
    public void setDamage(final int damage) {
        for (Mob m : mobs) {
            if (!(m instanceof Player)) {
                m.setDamage(damage);
            }
        }
    }

    @Override
    public Dimension getDimension() {
        return dimension;
    }

    /**
     * Ritorna la luminosità del livello..
     * 
     * @return Intensità luminosa del livello.
     */

    public static int getBrightness() {
        return brightness;
    }
    
    public Vector2<Integer> getPlayerPos(){
        return playerPos;
    }

}
