package editor;

import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.imageio.ImageIO;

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

public class EditorImpl implements Editor {

    private GUIEditor gui = new GUIEditor();
    public static final Vector2<Integer> DIMENSION = GUIEditor.getDimension();
    public static final int SCALE = GUIEditor.SCALE;
    private BufferedImage image = new BufferedImage(DIMENSION.getX(), DIMENSION.getY(), BufferedImage.TYPE_INT_RGB);
    private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
    private int[] tiles;
    private int[] mobsItems;
    private Level level;
    private Vector2<Integer> player = new Vector2Impl<Integer>(DIMENSION.getX() / 2, DIMENSION.getY() / 2);
    private Vector2<Integer> start;
    private List<int[]> tilesHistory = new ArrayList<>();
    private List<int[]> mobsItemsHistory = new ArrayList<>();
    private int ind = -1;
    private int ind1;
    private int playerRemoved = 0;
    private boolean undo;
    private boolean allSelected;

    public enum Tool {
        POSIZIONAMENTO, CANCELLAZIONE;
    }

    private Tool tool = Tool.POSIZIONAMENTO;
    private static final Editor EDITOR = new EditorImpl();

    private EditorImpl() {
    }

    public void newLevel(final Vector2<Integer> dimension) {
        tiles = new int[dimension.getX() * dimension.getY()];
        mobsItems = new int[dimension.getX() * dimension.getY()];
        Arrays.fill(tiles, 0xFF000000);
        Arrays.fill(mobsItems, 0xFF000000);
        createLevel();
        updateHistory();
    }

    private boolean loadLevel(final String fileName) {
        BufferedImage image;
        BufferedImage image1;
        try {
            image = ImageIO.read(EditorImpl.class.getResource("/levels/" + fileName));
            image1 = ImageIO.read(EditorImpl.class.getResource("/levels/mobs-items/" + fileName));
            tiles = new int[image.getWidth() * image.getHeight()];
            mobsItems = new int[image.getWidth() * image.getHeight()];
            image.getRGB(0, 0, image.getWidth(), image.getHeight(), tiles, 0, image.getWidth());
            image1.getRGB(0, 0, image.getWidth(), image.getHeight(), mobsItems, 0, image.getWidth());
        } catch (IOException i) {
            i.printStackTrace();
        }
        createLevel();
        updateHistory();
        if (level.getPlayer() != null) {
            playerRemoved = 1;
            return true;
        }
        return false;
    }

    public void createLevel() {
        level = new LevelImpl(tiles, mobsItems, level.getDimension());
    }

    public void save(final File fileName) {
        BufferedImage image = new BufferedImage(level.getDimension().getX(), level.getDimension().getY(),
                BufferedImage.TYPE_INT_ARGB);
        BufferedImage image1 = new BufferedImage(level.getDimension().getX(), level.getDimension().getY(),
                BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < level.getDimension().getY(); y++) {
            for (int x = 0; x < level.getDimension().getX(); x++) {
                int argb = tiles[x + y * level.getDimension().getX()];
                int argb1 = mobsItems[x + y * level.getDimension().getX()];
                image.setRGB(x, y, argb);
                image1.setRGB(x, y, argb1);
            }
        }
        try {
            ImageIO.write(image, "png", fileName);
            ImageIO.write(image1, "png",
                    new File(System.getProperty("user.dir") + "/res/levels/mobs-items/" + fileName));
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    public boolean undo() {
        ind1 = ind;
        ind--;
        tiles = tilesHistory.get(ind).clone();
        level.setTiles(tiles);
        mobsItems = mobsItemsHistory.get(ind).clone();
        createLevel();
        undo = true;
        if (ind == 0) {
            return true;
        }
        return false;
    }

    public boolean redo() {
        ind++;
        tiles = tilesHistory.get(ind).clone();
        mobsItems = mobsItemsHistory.get(ind).clone();
        createLevel();
        undo = false;
        if (ind == tilesHistory.size() - 1) {
            return true;
        }
        return false;
    }

    public void updateHistory() {
        tilesHistory.add(tiles.clone());
        mobsItemsHistory.add(mobsItems.clone());
        ind++;
        if (ind > 0)
            gui.getUndoMenuItem().setEnabled(true);
        if (undo) {
            gui.getRedoMenuItem().setEnabled(false);
            tilesHistory.removeAll(tilesHistory.subList(ind1, ind1 + tilesHistory.size() - ind - 1));
            mobsItemsHistory.removeAll(mobsItemsHistory.subList(ind1, ind1 + mobsItemsHistory.size() - ind - 1));
        }
    }

    public void toolsActions(final boolean dragging) {
		int[] tilesCopy = tiles.clone();
		int[] mobsItemsCopy = mobsItems.clone();
		if (tool == Tool.POSIZIONAMENTO) {
			if (gui.getTilesComboBox().getSelectedIndex() != -1) {
				if (allSelected) {
					Arrays.fill(tiles, TileImpl.getTiles().get(gui.getTilesComboBox().getSelectedIndex()).levelColor);
					level.setTiles(tiles);
					allSelected = false;
				} else {
					tiles[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] = TileImpl.getTiles().get(gui.getTilesComboBox().getSelectedIndex()).levelColor;
					level.setTiles(tiles);
				}
			} else if (gui.getMobsComboBox().getSelectedIndex() != -1) {
				mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] = MobImpl.ENEMIES[gui.getMobsComboBox().getSelectedIndex() + playerRemoved].levelColor;
				createLevel();
				if (MobImpl.ENEMIES[gui.getMobsComboBox().getSelectedIndex() + playerRemoved] instanceof Player) {
					gui.getMobsComboBox().removeItemAt(0);
					gui.getMobsComboBox().setSelectedIndex(-1);
					playerRemoved = 1;
				}
			} else if (gui.getItemsComboBox().getSelectedIndex() != -1) {
				mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] = ItemImpl.ITEMS[gui.getItemsComboBox().getSelectedIndex()].levelColor;
				createLevel();
			}
		} else {
			if (allSelected) {
				Arrays.fill(tiles, 0xFF000000);
				Arrays.fill(mobsItems, 0xFF000000);
				createLevel();
				allSelected = false;
			} else {
				boolean b = false;
				for (int i = 0; i < MobImpl.ENEMIES.length; i++) {
					if (mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] == MobImpl.ENEMIES[i].levelColor) {
						b = true;
					}
				}
				for (int i = 0; i < ItemImpl.ITEMS.length; i++) {
					if (mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] == ItemImpl.ITEMS[i].levelColor) {
						b = true;
					}
				}
				if (b) {
					if (mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] == MobImpl.ENEMIES[0].levelColor) {
						ArrayList<String> options = new ArrayList<>();
						for (int i = 0; i < getMobsComboBox().getItemCount(); i++) {
							options.add(getMobsComboBox().getItemAt(i));
						}
						getMobsComboBox().removeAllItems();
						getMobsComboBox().addItem("Player");
						for (String s : options) {
							getMobsComboBox()addItem(s);
						}
						getMobsComboBox().setSelectedIndex(-1);
						playerRemoved = 0;
					}
					mobsItems[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] = 0xFF000000;
					createLevel();
				} else {
					tiles[(player.getX() + (gui.getCursorPosition().getX() / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (gui.getCursorPosition().getY() / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * level.getDimension().getX()] = 0xFF000000;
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

    public void mapMovement(final int scrollVelocity) {
        if (start.getX() == -1 && start.getY() == -1) {
            start.set(player.getX(), player.getY());
        }
        if (gui.getCursorPosition().getX() < gui.getCursorStartPosition().getX()) {
            player.setX(
                    (int) (start.getX() + Math.abs(gui.getCursorStartPosition().getX() - gui.getCursorPosition().getX())
                            * (scrollVelocity / 10.0)));
        } else if (gui.getCursorPosition().getX() > gui.getCursorStartPosition().getX()) {
            player.setX(
                    (int) (start.getX() - Math.abs(gui.getCursorStartPosition().getX() - gui.getCursorPosition().getX())
                            * (scrollVelocity / 10.0)));
        }
        if (gui.getCursorPosition().getY() < gui.getCursorStartPosition().getY()) {
            player.setY(
                    (int) (start.getY() + Math.abs(gui.getCursorStartPosition().getY() - gui.getCursorPosition().getY())
                            * (scrollVelocity / 10.0)));
        } else if (gui.getCursorPosition().getY() > gui.getCursorStartPosition().getY()) {
            player.setY(
                    (int) (start.getY() - Math.abs(gui.getCursorStartPosition().getY() - gui.getCursorPosition().getY())
                            * (scrollVelocity / 10.0)));
        }
        if (player.getX() < DIMENSION.getX() / 2)
            player.setX(DIMENSION.getX() / 2);
        else if (player.getX() > level.getDimension().getX() * TileImpl.TILE_SIZE - DIMENSION.getX() / 2)
            player.setX(level.getDimension().getX() * TileImpl.TILE_SIZE - DIMENSION.getX() / 2);
        if (player.getY() < DIMENSION.getY() / 2)
            player.setY(DIMENSION.getY() / 2);
        else if (player.getY() > level.getDimension().getY() * TileImpl.TILE_SIZE - DIMENSION.getY() / 2)
            player.setY(level.getDimension().getY() * TileImpl.TILE_SIZE - DIMENSION.getY() / 2);
    }

    public void update() {
        if (level != null) {
            level.update((21 - gui.getLuminositySlider().getValue()) * 10);
        }
    }

    public void render() {
        BufferStrategy bs = null;
        Graphics g = null;
        if (level != null) {
            bs = gui.getCanvas().getBufferStrategy();
            if (bs == null) {
                gui.getCanvas().createBufferStrategy(3);
                return;
            }
            Vector2<Integer> scroll = new Vector2Impl<>(
                    player.getX() - ScreenImpl.getScreen().getDimension().getX() / 2,
                    player.getY() - ScreenImpl.getScreen().getDimension().getY() / 2);
            level.render(scroll);
            if (allSelected) {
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
            g.drawImage(image, 0, 0, gui.getCanvas().getWidth(), gui.getCanvas().getHeight(), null);
            if (gui.getGridCheckBox().isSelected()) {
                for (int i = 0; i < DIMENSION.getX() / TileImpl.TILE_SIZE + 1; i++) {
                    g.drawLine(
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs(DIMENSION.getX() * SCALE / 2 - player.getX() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            0,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs(DIMENSION.getX() * SCALE / 2 - player.getX() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            DIMENSION.getY() * SCALE);
                }
                for (int i = 0; i < DIMENSION.getY() / TileImpl.TILE_SIZE + 1; i++) {
                    g.drawLine(0,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs(DIMENSION.getY() * SCALE / 2 - player.getY() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)),
                            level.getDimension().getX() * SCALE,
                            i * TileImpl.TILE_SIZE * SCALE
                                    - (Math.abs(DIMENSION.getY() * SCALE / 2 - player.getY() * SCALE)
                                            % (TileImpl.TILE_SIZE * SCALE)));
                }
            }
            g.dispose();
            bs.show();
        }
        if (gui.isExited()) {
            if (bs != null)
                bs.dispose();
            if (g != null)
                g.dispose();
            gui.dispose();
            Game.setEnable(true);
        }
    }

    public void resetPlayerStartPosition() {
        start.set(-1, -1);
    }

    public void setTool(final Tool tool) {
        this.tool = tool;
    }

    public void setAllSelected(final boolean allSelected) {
        this.allSelected = allSelected;
    }

    public Editor getEditor() {
        return EDITOR;
    }
}
