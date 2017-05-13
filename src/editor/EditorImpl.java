package editor;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Dimension2D;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import javax.imageio.ImageIO;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;

import entity.Player;
import entity.items.ItemImpl;
import entity.mob.MobImpl;
import game.Game;
import graphics.ScreenImpl;
import level.Level;
import level.LevelImpl;
import level.tile.TileImpl;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

public class EditorImpl implements Editor{

    public static final Dimension DIMENSION = GUI.getDimension();
    public static final int SCALE = GUI.SCALE;
    private BufferedImage image = new BufferedImage((int) DIMENSION.getWidth(), (int) DIMENSION.getHeight(),
            BufferedImage.TYPE_INT_RGB);
    private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    private Canvas canvas = GUI.getCanvas();
    private int[] tiles;
    private int[] mobsItems;
    private Level level;
    private Vector2<Integer> player = new Vector2Impl<Integer>((int) DIMENSION.getWidth() / 2,
            (int) DIMENSION.getHeight() / 2);
    private Dimension dimension = new Dimension();
    private ArrayList<int[]> tilesHistory = new ArrayList<>();
    private ArrayList<int[]> mobsItemsHistory = new ArrayList<>();
    private int historyIndex = -1;
    private int undoIndex;
    private boolean undo;

    public enum Tool {
        POSIZIONAMENTO, CANCELLAZIONE;
    }

    public enum CheckboxType {
        TILE, MOB, ITEM;
    }

    public void newLevel(final Dimension dimension) {
        this.dimension.setSize(dimension);
        tiles = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        mobsItems = new int[(int) (dimension.getWidth() * dimension.getHeight())];
        Arrays.fill(tiles, 0xFF000000);
        Arrays.fill(mobsItems, 0xFF000000);
        createLevel();
        updateHistory();
    }

    public void loadLevel(final String fileName) {
        BufferedImage image;
        BufferedImage image1;
        try {
            image = ImageIO.read(Editor.class.getResource("/levels/" + fileName));
            image1 = ImageIO.read(Editor.class.getResource("/levels/mobs-items/" + fileName));
            dimension.setSize(image.getWidth(), image.getHeight());
            tiles = new int[(int) (dimension.getWidth() * dimension.getHeight())];
            mobsItems = new int[(int) (dimension.getHeight() * dimension.getHeight())];
            image.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), tiles, 0,
                    (int) dimension.getWidth());
            image1.getRGB(0, 0, (int) dimension.getWidth(), (int) dimension.getHeight(), mobsItems, 0,
                    (int) dimension.getWidth());
        } catch (IOException i) {
            i.printStackTrace();
        }
        createLevel();
        updateHistory();
    }

    public void undo() {
        undoIndex = historyIndex;
        historyIndex--;
        tiles = tilesHistory.get(historyIndex).clone();
        mobsItems = mobsItemsHistory.get(historyIndex).clone();
        createLevel();
        undo = true;
    }

    public void redo() {
        historyIndex++;
        tiles = tilesHistory.get(historyIndex).clone();
        mobsItems = mobsItemsHistory.get(historyIndex).clone();
        createLevel();
        undo = false;
    }

    public void update() {
        if (level != null) {
            level.update((21 - GUI.getLuminosity()) * 10);
        }
    }

    public void render() {
        BufferStrategy bs = null;
        Graphics g = null;
        if (level != null) {
            bs = canvas.getBufferStrategy();
            if (bs == null) {
                canvas.createBufferStrategy(3);
                return;
            }
            Vector2<Integer> scroll = new Vector2Impl<>(
                    player.getX() - (int) ScreenImpl.getScreen().getDimension().getWidth() / 2,
                    player.getY() - (int) ScreenImpl.getScreen().getDimension().getHeight() / 2);
            level.render(scroll);
            if (GUI.isSelected()) {
                for (int i = 0; i < pixels.length; i++) {
                    pixels[i] = ScreenImpl.getScreen().getOriginalPixels()[i];
                    pixels[i] = Color.alphaBlendingSelect(pixels[i], 150, 0x0000FF);
                }
            } else {
                for (int i = 0; i < pixels.length; i++) {
                    pixels[i] = ScreenImpl.getScreen().getPixels()[i];
                }
            }
            g = bs.getDrawGraphics();
            g.drawImage(image, 0, 0, canvas.getWidth(), canvas.getHeight(), null);
            if (GUI.isGridEnabled()) {
                for (int i = 0; i < (int) DIMENSION.getWidth() / TileImpl.TILE_SIZE + 1; i++) {
                    g.drawLine(
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs((int) DIMENSION.getWidth() * SCALE / 2 - player.getX() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            0,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs((int) DIMENSION.getWidth() * SCALE / 2 - player.getX() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            (int) DIMENSION.getHeight() * SCALE);
                }
                for (int i = 0; i < (int) DIMENSION.getHeight() / TileImpl.TILE_SIZE + 1; i++) {
                    g.drawLine(0,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs((int) DIMENSION.getHeight() * SCALE / 2 - player.getY() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            (int) DIMENSION.getWidth() * SCALE,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs((int) DIMENSION.getHeight() * SCALE / 2 - player.getY() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)));
                }
            }
            g.dispose();
            bs.show();
        }
        if (GUI.isExited()) {
            if (bs != null)
                bs.dispose();
            if (g != null)
                g.dispose();
            GUI.dispose();
            Game.setEnable(true);
        }
    }

    public void createLevel() {
        level = new LevelImpl(tiles, mobsItems, dimension);
    }

    public void updateHistory() {
        tilesHistory.add(Arrays.copyOf(tiles, tiles.length));
        mobsItemsHistory.add(Arrays.copyOf(mobsItems, mobsItems.length));
        historyIndex++;
        if (undo) {
            tilesHistory.removeAll(tilesHistory.subList(undoIndex, undoIndex + tilesHistory.size() - historyIndex - 1));
            mobsItemsHistory.removeAll(mobsItemsHistory.subList(undoIndex, undoIndex + mobsItemsHistory.size() - historyIndex - 1));
        }
    }

    public void save() {
        if (level.getPlayer() == null) {
            JOptionPane.showMessageDialog(null, "Nel livello non è presente un player, inseriscilo prima di continuare",
                    "Errore di salvataggio", JOptionPane.WARNING_MESSAGE);
        } else {
            JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
            int input = j.showSaveDialog(null);
            if (input == JFileChooser.APPROVE_OPTION) {
                BufferedImage image = new BufferedImage((int) dimension.getWidth(), (int) dimension.getHeight(),
                        BufferedImage.TYPE_INT_ARGB);
                BufferedImage image1 = new BufferedImage((int) dimension.getWidth(), (int) dimension.getHeight(),
                        BufferedImage.TYPE_INT_ARGB);
                for (int y = 0; y < (int) dimension.getHeight(); y++) {
                    for (int x = 0; x < (int) dimension.getWidth(); x++) {
                        int argb = tiles[x + y * (int) dimension.getWidth()];
                        int argb1 = mobsItems[x + y * (int) dimension.getWidth()];
                        image.setRGB(x, y, argb);
                        image1.setRGB(x, y, argb1);
                    }
                }
                try {
                    ImageIO.write(image, "png", j.getSelectedFile());
                    ImageIO.write(image1, "png", new File(System.getProperty("user.dir") + "/res/levels/mobs-items/"
                            + j.getSelectedFile().getName()));
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    public void toolsActions(final Tool tool, final Vector2<Integer> mousePosition, final CheckboxType type,
            final int index, final boolean dragging) {
        int[] tilesCopy = tiles.clone();
        int[] mobsItemsCopy = mobsItems.clone();
        if (tool == Tool.POSIZIONAMENTO) {
            if (type == CheckboxType.TILE) {
                if (GUI.isSelected()) {
                    Arrays.fill(tiles, TileImpl.getTiles().get(index).getLevelColor());
                    level.setTiles(tiles);
                    GUI.deselect();
                } else {
                    tiles[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE) * (int) dimension.getWidth()] = TileImpl.getTiles().get(index)
                                            .getLevelColor();
                    level.setTiles(tiles);
                }
            } else if (type == CheckboxType.MOB) {
                mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                        / TileImpl.TILE_SIZE
                        + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                / TileImpl.TILE_SIZE) * (int) dimension.getWidth()] = LevelImpl.ENEMIES[index
                                        + GUI.isPlayerRemoved()].levelColor;
                createLevel();
                if (LevelImpl.ENEMIES[index + GUI.isPlayerRemoved()] instanceof Player) {
                    GUI.removePlayer();
                }
            } else if (type == CheckboxType.ITEM) {
                mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                        / TileImpl.TILE_SIZE
                        + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                / TileImpl.TILE_SIZE) * (int) dimension.getWidth()] = LevelImpl.ITEMS[index].levelColor;
                createLevel();
            }
        } else {
            if (GUI.isSelected()) {
                Arrays.fill(tiles, 0xFF000000);
                Arrays.fill(mobsItems, 0xFF000000);
                createLevel();
                GUI.deselect();
                GUI.addPlayer();
            } else {
                boolean b = false;
                for (int i = 0; i < LevelImpl.ENEMIES.length; i++) {
                    if (mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE)
                                    * (int) dimension.getWidth()] == LevelImpl.ENEMIES[i].levelColor) {
                        b = true;
                    }
                }
                for (int i = 0; i < LevelImpl.ITEMS.length; i++) {
                    if (mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE)
                                    * (int) dimension.getWidth()] == LevelImpl.ITEMS[i].levelColor) {
                        b = true;
                    }
                }
                if (b) {
                    if (mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE)
                                    * (int) dimension.getWidth()] == LevelImpl.ENEMIES[0].levelColor) {
                        GUI.addPlayer();
                    }
                    mobsItems[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE) * (int) dimension.getWidth()] = 0xFF000000;
                    createLevel();
                } else {
                    tiles[(player.getX() + (mousePosition.getX() / SCALE - (int) DIMENSION.getWidth() / 2))
                            / TileImpl.TILE_SIZE
                            + ((player.getY() + (mousePosition.getY() / SCALE - (int) DIMENSION.getHeight() / 2))
                                    / TileImpl.TILE_SIZE) * (int) dimension.getWidth()] = 0xFF000000;
                    level.setTiles(tiles);
                }
            }
        }
        if (!dragging) {
            boolean b = false;
            for (int i = 0; i < tiles.length; i++) {
                if (tiles[i] != tilesCopy[i] || mobsItems[i] != mobsItemsCopy[i]) {
                    b = true;
                    break;
                }
            }
            if (b) {
                updateHistory();
            }

        }
    }

    public void mapMovement(final Vector2<Integer> mousePosition, final Vector2<Integer> mouseStartPosition,
            final Vector2<Integer> playerStartPosition, final int scrollVelocity) {
        if (mousePosition.getX() < mouseStartPosition.getX()) {
            player.setX((int) (playerStartPosition.getX()
                    + Math.abs(mouseStartPosition.getX() - mousePosition.getX()) * (scrollVelocity / 10.0)));
        } else if (mousePosition.getX() > mouseStartPosition.getX()) {
            player.setX((int) (playerStartPosition.getX()
                    - Math.abs(mouseStartPosition.getX() - mousePosition.getX()) * (scrollVelocity / 10.0)));
        }
        if (mousePosition.getY() < mouseStartPosition.getY()) {
            player.setY((int) (playerStartPosition.getY()
                    + Math.abs(mouseStartPosition.getY() - mousePosition.getY()) * (scrollVelocity / 10.0)));
        } else if (mousePosition.getY() > mouseStartPosition.getY()) {
            player.setY((int) (playerStartPosition.getY()
                    - Math.abs(mouseStartPosition.getY() - mousePosition.getY()) * (scrollVelocity / 10.0)));
        }
        if (player.getX() < (int) DIMENSION.getWidth() / 2)
            player.setX((int) DIMENSION.getWidth() / 2);
        else if (player.getX() > (int) dimension.getWidth() * TileImpl.TILE_SIZE - (int) DIMENSION.getWidth() / 2)
            player.setX((int) dimension.getWidth() * TileImpl.TILE_SIZE - (int) DIMENSION.getWidth() / 2);
        if (player.getY() < (int) DIMENSION.getHeight() / 2)
            player.setY((int) DIMENSION.getHeight() / 2);
        else if (player.getY() > (int) dimension.getHeight() * TileImpl.TILE_SIZE - (int) DIMENSION.getHeight() / 2)
            player.setY((int) dimension.getHeight() * TileImpl.TILE_SIZE - (int) DIMENSION.getHeight() / 2);
    }
}
