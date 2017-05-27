package level;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import javax.imageio.ImageIO;

import entity.Entity;
import entity.Player;
import entity.items.Bed;
import entity.items.BigPotion;
import entity.items.GoldChest;
import entity.items.Helm;
import entity.items.House;
import entity.items.HouseDoor;
import entity.items.ItemImpl;
import entity.items.Items;
import entity.items.Key;
import entity.items.KeyDoor;
import entity.items.Ladder;
import entity.items.NormalChest;
import entity.items.Potion;
import entity.items.Well;
import entity.mob.Mob;
import entity.mob.MobImpl;
import entity.mob.enemy.Enemy;
import entity.mob.sheep.Sheep;
import entity.particle.Particle;
import entity.projectile.Projectile;
import game.Game;
import graphics.ScreenImpl;
import level.tile.Tile;
import level.tile.TileImpl;
import level.tile.TorchTile;
import level.tile.TreeTile;
import level.tile.WallTile;
import menu.menu.Difficulty;
import util.Vector2;
import util.Vector2Impl;

/** Classe Level. */

public final class LevelImpl implements Level {

    private Dimension dimension;
    private int[] tiles;
    private int[] mobsItems;
    private boolean[] solidTiles;
    private static int time;
    private int brightness;
    private static final int MAX_BRIGHTNESS = 210;
    private static final int MAX_LUMINOSITY = 255;
    private static final int STEP_VANISH_TIME = 80;
    private static final double LUMINOSITY_MULTIPLICATOR = 0.9;
    private boolean day;
    private Player player;
    private final List<Mob> mobs = new ArrayList<>();
    private final List<Items> items = new ArrayList<>();
    private final List<Vector2<Integer>> treeCoordinates = new ArrayList<>();
    private final List<Vector2<Integer>> torchCoordinates = new ArrayList<>();
    private double[] tilesIntensity;
    private final List<Projectile> projectiles = new ArrayList<>();
    private final List<Particle> particles = new ArrayList<>();
    private final List<Vector2<Integer>> sandSteps = new ArrayList<>();
    private final List<Vector2<Integer>> wallCoordinates = new ArrayList<>();
    private final List<Integer> sandStepsTimers = new ArrayList<>();
    private final Vector2<Integer> playerScreenPosition = new Vector2Impl<Integer>(0, 0);
    private Vector2<Integer> playerPos;
    private int luminosity;
    // private boolean waterfall;
    /** Array contenente tutti i possibili Mobs aggiungibili al livello. */
    public static final List<Mob> MOBS = Collections.unmodifiableList(Arrays.asList(new Player(0xFF00FF7B, "Player"),
            new Enemy(0xFFFF0000, "Enemy"), new Sheep(0xFFC86BFF, "Sheep")));
    /** Array contenente tutti i possibili Oggetti aggiungibili al livello. */
    public static final List<Items> ITEMS = Collections
            .unmodifiableList(Arrays.asList(new Potion(0xFF7FEEFF, "Potion"), new BigPotion(0xFF60ECFF, "BigPotion"),
                    new Helm(0xFFC0C0C0, "Helm"), new NormalChest(0xFFDAD45E, "NormalChest"),
                    new GoldChest(0xFFFFFF23, "GoldChest"), new KeyDoor(0xFF854C30, "Key Door"),
                    new Key(0xFFFFE45E, "Key"), new Well(0xFFEEAAEE, "Well"), new HouseDoor(0xFF555555, "House Door"),
                    new Ladder(0xFF444444, "Ladder"), new House(0xFF666666, "House"), new Bed(0xFFFF00DC, "Bed")));

    private static final int DAY_DURATION = 20;
    private static final String ERROR_MESSAGE = "La luminosità fissata deve essere compresa tra -1 e 255";

    /**
     * Enum in cui sono definiti tutti i livelli selezionabili.
     */
    public enum Level {
        /** Livello principale. */
        MAIN("/levels/level.png", "/levels/mobs-items/level.png", -1),
        /** Livello pozzo. */
        PIT("/levels/pitLevel.png", "/levels/mobs-items/pitLevel.png", 150),
        /** Livello casa. */
        HOUSE("/levels/house.png", "/levels/mobs-items/house.png", 0);

        private String levelPath;
        private String mobsItemsPath;
        private int luminosity;

        Level(final String levelPath, final String mobsItemsPath, final int luminosity) {
            this.levelPath = levelPath;
            this.mobsItemsPath = mobsItemsPath;
            this.luminosity = luminosity;
        }

        /**
         * Ritorna il percorso del file in cui è definito il livello.
         * 
         * @return Percorso file mobs/items.
         */
        public String getlevelPath() {
            return levelPath;
        }

        /**
         * Ritorna il percorso del file in cui sono definiti i mobs/items
         * presenti nel livello.
         * 
         * @return Percorso file livello.
         */
        public String getmobsItemsPath() {
            return mobsItemsPath;
        }

        /**
         * Ritorna la luminosità del livello.
         * 
         * @return la luminosità fissata del livello o -1 se la luminosità è
         *         variabile
         */
        public int getLuminosity() {
            return luminosity;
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
     * @param luminosity
     *            Luminosità fissata del livello oppure -1 se la luminosità è
     *            variabile.
     * 
     */
    public LevelImpl(final String levelPath, final String mobsItemsPath, final int luminosity) {
        if (luminosity > MAX_LUMINOSITY || luminosity < -1) {
            throw new IllegalArgumentException();
        }
        this.luminosity = luminosity;
        if (luminosity != -1) {
            brightness = luminosity;
        }
        BufferedImage image;
        BufferedImage image1;
        try {
            image = ImageIO.read(LevelImpl.class.getResource(levelPath));
            image1 = ImageIO.read(LevelImpl.class.getResource(mobsItemsPath));
            dimension = new Dimension(image.getWidth(), image.getHeight());
            tiles = new int[(int) (dimension.getWidth() * dimension.getHeight())];
            tilesIntensity = new double[(int) (dimension.getWidth() * dimension.getHeight())];
            Arrays.fill(tilesIntensity, 1);
            mobsItems = new int[(int) (dimension.getWidth() * dimension.getHeight())];
            image.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), tiles, 0,
                    (int) dimension.getWidth());
            image1.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), mobsItems, 0,
                    (int) dimension.getWidth());
        } catch (IOException e) {
            e.printStackTrace();
        }
        addMobs();
        findLightIntensity();
        solidTiles = new boolean[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(solidTiles, false);
        findSolidTiles();
        BufferedImage image2 = new BufferedImage((int) dimension.getWidth(), (int) dimension.getHeight(),
                BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < (int) dimension.getHeight(); y++) {
            for (int x = 0; x < (int) dimension.getWidth(); x++) {
                int argb;
                if (solidTiles[x + y * (int) dimension.getWidth()]) {
                    argb = 0xFF000000;
                } else {
                    argb = 0xFFFFFFFF;
                }
                image2.setRGB(x, y, argb);
            }
        }
        try {
            ImageIO.write(image2, "png", new File(System.getProperty("user.dir") + "/res/levels/mobs-items/ciao.png"));
        } catch (IOException e1) {
            e1.printStackTrace();
        }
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
     * @param luminosity
     *            Luminosità fissata del livello oppure -1 se la luminosità è
     *            variabile.
     * 
     */

    public LevelImpl(final int[] tiles, final int[] mobsItems, final Dimension dimension, final int luminosity) {
        if (luminosity > MAX_LUMINOSITY || luminosity < -1) {
            throw new IllegalArgumentException(ERROR_MESSAGE);
        }
        if (tiles.length != (int) (dimension.getHeight() * dimension.getWidth())) {
            throw new IllegalArgumentException("Dimensione livello non corretta");
        }
        this.luminosity = luminosity;
        if (luminosity != -1) {
            brightness = luminosity;
        }
        this.tiles = tiles.clone();
        this.mobsItems = mobsItems.clone();
        this.dimension = new Dimension(dimension);
        tilesIntensity = new double[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(tilesIntensity, 1);
        findLightIntensity();
        addMobs();
        if (playerPos != null) {
            this.add(new Player(playerPos, null));
        } else if (!Game.getGame().isEditor()) {
            throw new IllegalArgumentException("Il livello deve contenere un player");
        }
        solidTiles = new boolean[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(solidTiles, false);
        findSolidTiles();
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
                        this.add(ITEMS.get(i2).getClass().getConstructor(Vector2.class).newInstance(
                                new Vector2Impl<Integer>((i % (int) dimension.getWidth()) * TileImpl.TILE_SIZE,
                                        (i / (int) dimension.getWidth()) * TileImpl.TILE_SIZE)));

                    } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                            | InvocationTargetException | NoSuchMethodException | SecurityException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    @Override
    public void findLightIntensity() {
        double maxDistance, distance;
        int tileIndex;
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                final Tile t = getTile(new Vector2Impl<Integer>(x, y));
                if (t.isEmitter()) {
                    maxDistance = t.getLightRadius() + (t.getLightRadius() / 2);
                    for (int i = -t.getLightRadius(); i <= t.getLightRadius(); i++) {
                        for (int i2 = -t.getLightRadius(); i2 <= t.getLightRadius(); i2++) {
                            distance = Math.abs(i) + Math.abs(i2);
                            tileIndex = (x + i2) + (y + i) * (int) dimension.getWidth();
                            if (distance == 0) {
                                tilesIntensity[tileIndex] = 0;
                            } else {
                                if (distance <= maxDistance) {
                                    if (tilesIntensity[tileIndex] == 1) {
                                        tilesIntensity[tileIndex] = (distance / maxDistance) * LUMINOSITY_MULTIPLICATOR;
                                    } else {
                                        final double intensity = (1 - tilesIntensity[tileIndex])
                                                + (1 - ((distance / maxDistance) * LUMINOSITY_MULTIPLICATOR));
                                        tilesIntensity[tileIndex] = 1 - (intensity > 1 ? 1 : intensity);
                                    }
                                } else {
                                    tilesIntensity[tileIndex] = 1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void findSolidTiles() {
        final List<Items> items = getSolidItems();
        for (int y = 0; y < dimension.getHeight(); y++) {
            for (int x = 0; x < dimension.getWidth(); x++) {
                for (final Items it : items) {
                    final Vector2<Integer> position = new Vector2Impl<Integer>(
                            it.getPosition().getX() / TileImpl.TILE_SIZE, it.getPosition().getY() / TileImpl.TILE_SIZE);
                    if (position.equals(new Vector2Impl<Integer>(x, y))) {
                        for (int y1 = y - it.getOffset().getY(); y1 < y - it.getOffset().getY()
                                + it.getDimension().getHeight(); y1++) {
                            for (int x1 = x - it.getOffset().getX(); x1 < x - it.getOffset().getX()
                                    + it.getDimension().getWidth(); x1++) {
                                solidTiles[x1 + y1 * (int) dimension.getWidth()] = true;
                            }
                        }
                        break;
                    }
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
            final Tile tile = TileImpl.getTiles().get(i);
            if (tiles[position.getX() + position.getY() * (int) dimension.getWidth()] == tile.getLevelColor()) {
                return tile;
            }
        }

        return TileImpl.VOID;

    }

    @Override
    public int getTile2(final Vector2<Integer> position, final Vector2<Integer> offset) {
        final int x = position.getX() + offset.getX();
        final int y = position.getY() + offset.getY();
        if (x < 0 || y < 0 || x >= dimension.getWidth() || y >= dimension.getHeight()) {
            return -1;
        }
        return tiles[x + y * (int) dimension.getWidth()];
    }

    @Override
    public double getLightIntensity(final Mob m) {
        double radius, distance;
        final List<Double> lights = new ArrayList<>();

        for (int i = 0; i < torchCoordinates.size(); i++) {
            final Vector2<Integer> l = torchCoordinates.get(i);
            distance = Vector2Impl.getDistance(
                    new Vector2Impl<Integer>(l.getX() * TileImpl.TILE_SIZE + TileImpl.TILE_SIZE / 2,
                            l.getY() * TileImpl.TILE_SIZE),
                    new Vector2Impl<Integer>(
                            m.getPosition().getX()
                                    + ((int) m.getSprite().getDimension().getWidth() / 2 - m.getRenderXOffset()),
                            m.getPosition().getY()));
            radius = getTile(l).getLightRadius();
            if (distance <= (radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2)) {
                lights.add(distance / ((radius * TileImpl.TILE_SIZE) + (TileImpl.TILE_SIZE / 2)));
            }
        }
        if (lights.isEmpty()) {
            return -1;
        }
        return Collections.min(lights);
    }

    @Override
    public void update(final int fixedLuminosity) {
        if (fixedLuminosity < -1 || fixedLuminosity > MAX_LUMINOSITY) {
            throw new IllegalArgumentException(ERROR_MESSAGE);
        }
        time++;
        if (time == Integer.MAX_VALUE) {
            time = 0;
        }

        if (time % DAY_DURATION == 0) {
            updateTime(fixedLuminosity);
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

        for (final Tile t : TileImpl.getTiles()) {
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

        /*
         * if (waterfall && !Game.getGame().isEditor()) { waterfall = false; if
         * (SoundImpl.WATERFALL.isStopped()) { SoundImpl.WATERFALL.play(true); }
         * } else { SoundImpl.WATERFALL.stop(); }
         */
    }

    private void updateTime(final int fixedLuminosity) {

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
        final List<Mob> result = new ArrayList<>();
        for (int i = 0; i < mobs.size(); i++) {
            final Mob m = mobs.get(i);
            if (m.equals(e)) {
                continue;
            }
            final double distance = Vector2Impl.getDistance(m.getPosition(), e.getPosition());
            if (distance <= radius) {
                result.add(m);
            }
        }
        return result;
    }

    @Override
    public List<Items> getItems(final Entity e, final int radius) {
        final List<Items> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            final Items m = items.get(i);
            if (m.equals(e)) {
                continue;
            }
            final double distance = Vector2Impl.getDistance(m.getPosition(), e.getPosition());
            if (distance <= radius && m.isSolid()) {
                result.add(m);
            }
        }
        return result;
    }

    @Override
    public void render(final Vector2<Integer> scroll) {
        if (!Game.getGame().isEditor()) {
            if (scroll.getX() < 0
                    || scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                            - ScreenImpl.getScreen().getDimension().getWidth())
                    || scroll.getY() < 0 || scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                            - ScreenImpl.getScreen().getDimension().getHeight())) {
                if (scroll.getX() < 0) {
                    playerScreenPosition.setX((Game.getGame().getWindowWidth() / 2 + scroll.getX() * Game.SCALE)
                            + player.getRenderXOffset() * Game.SCALE);
                    scroll.setX(0);
                }
                if (scroll.getX() > ((dimension.getWidth() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getWidth())) {
                    playerScreenPosition.setX((Game.getGame().getWindowWidth() / 2
                            + (scroll.getX() - (((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                                    - (int) ScreenImpl.getScreen().getDimension().getWidth())) * Game.SCALE)
                            + player.getRenderXOffset() * Game.SCALE);
                    scroll.setX((((int) dimension.getWidth() * TileImpl.TILE_SIZE)
                            - (int) ScreenImpl.getScreen().getDimension().getWidth()));
                }
                if (scroll.getY() < 0) {
                    playerScreenPosition.setY(Game.getGame().getWindowHeight() / 2 + scroll.getY() * Game.SCALE);
                    scroll.setY(0);
                }
                if (scroll.getY() > ((dimension.getHeight() * TileImpl.TILE_SIZE)
                        - ScreenImpl.getScreen().getDimension().getHeight())) {
                    playerScreenPosition.setY(Game.getGame().getWindowHeight() / 2
                            + (scroll.getY() - (((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                                    - (int) ScreenImpl.getScreen().getDimension().getHeight())) * Game.SCALE);
                    scroll.setY((((int) dimension.getHeight() * TileImpl.TILE_SIZE)
                            - (int) ScreenImpl.getScreen().getDimension().getHeight()));
                }
            } else {
                playerScreenPosition.set((Game.getGame().getWindowWidth() / 2) + player.getRenderXOffset() * Game.SCALE,
                        Game.getGame().getWindowHeight() / 2);
            }
        }
        ScreenImpl.getScreen().setOffset(scroll);

        final int x0 = scroll.getX() / TileImpl.TILE_SIZE;
        int x1 = (scroll.getX() + (int) ScreenImpl.getScreen().getDimension().getWidth() + TileImpl.TILE_SIZE)
                / TileImpl.TILE_SIZE;
        if (x1 > dimension.getWidth()) {
            x1 = (int) dimension.getWidth();
        }
        final int y0 = scroll.getY() / TileImpl.TILE_SIZE;
        int y1 = (scroll.getY() + (int) ScreenImpl.getScreen().getDimension().getHeight() + (TileImpl.TILE_SIZE * 3))
                / TileImpl.TILE_SIZE;
        if (y1 > dimension.getHeight()) {
            y1 = (int) dimension.getHeight();
        }

        Tile t;
        for (int y = y0; y < y1; y++) {
            for (int x = x0; x < x1; x++) {
                t = getTile(new Vector2Impl<Integer>(x, y));
                /*
                 * if (t.getName().equals("Waterfall")) { waterfall = true; }
                 */
                t.render(new Vector2Impl<Integer>(x, y), tilesIntensity[x + y * (int) dimension.getWidth()]);
            }
        }

        for (int i = 0; i < particles.size(); i++) {
            particles.get(i).render();
        }
        for (int i = 0; i < mobs.size(); i++) {
            mobs.get(i).renderBodies();
        }
        for (int i = 0; i < items.size(); i++) {
            items.get(i).render();
        }
        for (int i = 0; i < mobs.size(); i++) {
            mobs.get(i).renderHeads();
        }
        for (int i = 0; i < projectiles.size(); i++) {
            projectiles.get(i).render();
        }

        for (final Vector2<Integer> c : wallCoordinates) {
            if (getTile(c) instanceof WallTile) {
                ((WallTile) getTile(c)).renderTopSprite(c);
            }
        }

        for (final Vector2<Integer> c : treeCoordinates) {
            if (getTile(c) instanceof TreeTile) {
                ((TreeTile) getTile(c)).renderTopSprite(c);
            }
        }

        for (final Vector2<Integer> c : torchCoordinates) {
            if (getTile(c) instanceof TorchTile) {
                ((TorchTile) getTile(c)).renderTopSprite(c);
            }
        }
        if (!Game.getGame().isEditor()) {
            ScreenImpl.getScreen().renderHud(player.getHealth(), player.getMaxHealth());
        }
        treeCoordinates.clear();
        torchCoordinates.clear();
        wallCoordinates.clear();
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
        return playerScreenPosition;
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
    public void setDamage(final Difficulty diff) {
        int damage;
        final int cost30 = 30;
        if (diff == Difficulty.EASY) {
            damage = 10;
        } else {
            damage = cost30; // Danno triplicato.
        }
        for (final Mob m : mobs) {
            if (!(m instanceof Player)) {
                m.setDamage(damage);
            }
        }
    }

    @Override
    public Dimension getDimension() {
        return dimension;
    }

    @Override
    public int getBrightness() {
        return brightness;
    }

    @Override
    public Vector2<Integer> getPlayerPos() {
        return playerPos;
    }

    @Override
    public void addTorchCoordinate(final Vector2<Integer> position) {
        torchCoordinates.add(position);
    }

    @Override
    public void addTreeCoordinate(final Vector2<Integer> position) {
        treeCoordinates.add(position);
    }

    @Override
    public void addWallCoordinate(final Vector2<Integer> position) {
        wallCoordinates.add(position);
    }

    @Override
    public int getLuminosity() {
        return luminosity;
    }

    @Override
    public void setLuminosity(final int luminosity) {
        if (luminosity < -1 || luminosity > MAX_LUMINOSITY) {
            throw new IllegalArgumentException(ERROR_MESSAGE);
        }
        this.luminosity = luminosity;
    }

    @Override
    public void setBrightness(final int brightness) {
        if (brightness < 0 || brightness > MAX_BRIGHTNESS) {
            throw new IllegalArgumentException("La luminosità deve essere compresa tra 0 e MAX_BRIGHTNESS");
        }
        this.brightness = brightness;
    }

    @Override
    public boolean isDay() {
        return day;
    }

    @Override
    public void setDay(final boolean day) {
        this.day = day;
    }

    /**
     * Ritorna il valore della variabile che tiene conto del tempo.
     * 
     * @return Varibile timer.
     */
    public static int getTime() {
        return time;
    }

    /**
     * Setta il contatore temporale.
     * 
     * @param time
     *            Valore del contatore.
     */
    public static void setTime(final int time) {
        LevelImpl.time = time;
    }

    @Override
    public List<Items> getSolidItems() {
        final List<Items> list = new ArrayList<>();
        this.items.forEach(new Consumer<Items>() {
            @Override
            public void accept(final Items t) {
                if (t.isSolid()) {
                    list.add(t);
                }
            }
        });
        return list;
    }

    @Override
    public double[] getTilesIntensity() {
        return tilesIntensity.clone();
    }

    @Override
    public List<Mob> getMobs() {
        final List<Mob> result = new ArrayList<>();
        for (final Mob m : mobs) {
            if (!(m instanceof Player)) {
                result.add(m);
            }
        }
        return result;
    }

    @Override
    public void setMobs(final List<Mob> mobs) {
        this.mobs.clear();
        for (final Mob m : mobs) {
            add(m);
        }
    }

    @Override
    public List<Items> getItems() {
        return new ArrayList<>(items);
    }

    @Override
    public void setItems(final List<Items> items) {
        this.items.clear();
        for (final Items i : items) {
            add(i);
        }
    }
    
    public boolean [] getSolidTiles(){
        return solidTiles.clone();
    }

    @Override
    public boolean isSolidTileItem(Vector2<Integer> position, Vector2<Integer> movement) {
        return solidTiles[(Math.floorDiv(position.getX() + movement.getX(), TileImpl.TILE_SIZE))
                + (Math.floorDiv(position.getY() + movement.getY(), TileImpl.TILE_SIZE)) * (int) dimension.getWidth()];
    }

    @Override
    public List<Vector2<Integer>> getCoordinateMobs(Mob mob) {
        final List<Vector2<Integer>> result = new ArrayList<>();
        for (final Mob m : mobs) {
            if (!(m instanceof Player) && !m.equals(mob)) {
                result.add(new Vector2Impl<>(m.getPosition().getX() / TileImpl.TILE_SIZE,
                        m.getPosition().getY() / TileImpl.TILE_SIZE));
            }
        }
        return result;
    }

}
