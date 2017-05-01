package editor;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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

import entity.items.ItemImpl;
import entity.mob.MobImpl;
import entity.mob.Player;
import game.Game;
import graphics.ScreenImpl;
import level.Level;
import level.LevelImpl;
import level.tile.TileImpl;
import util.Color;
import util.Vector2;
import util.Vector2Impl;

public class EditorImpl extends JFrame implements Editor {

	private static final long serialVersionUID = 5195853676456414368L;
	public static final Vector2<Integer> DIMENSION = Game.getDimension();
	public static final int SCALE = Game.SCALE;
	private BufferedImage image = new BufferedImage(DIMENSION.getX(), DIMENSION.getY(), BufferedImage.TYPE_INT_RGB);
	private int[] pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
	private JPanel contentPane;
	private Canvas canvas = new Canvas();
	private int[] tiles;
	private int[] mobsItems;
	private Level level;
	private Vector2<Integer> player;
	private int startX = -1, startY = -1;
	private Vector2<Integer> dimension= new Vector2Impl<Integer>(0,0);
	private boolean c = false;
	private JComboBox<String> comboBox;
	private JComboBox<String> comboBox_1;
	private JComboBox<String> comboBox_2;
	private JMenuItem mntmNewMenuItem;
	private JMenuItem mntmNewMenuItem_1;
	private JSlider slider;
	private JSlider slider_1;
	private JCheckBox checkBox;
	private ArrayList<int[]> tilesHistory = new ArrayList<>();
	private ArrayList<int[]> mobsItemsHistory = new ArrayList<>();
	private int ind = -1;
	private int ind1;
	private boolean undo;
	private int playerRemoved = 0;
	private int mouseX = -1;
	private int mouseY = -1;
	private int startXm = -1;
	private int startYm = -1;
	private int button = -1;
	private boolean allSelected;
	private boolean dragging;

	private enum Tool {
		POSIZIONAMENTO, CANCELLAZIONE;
	}

	private Tool tool = Tool.POSIZIONAMENTO;
	private JMenuItem mntmSalva;
	private JMenuItem mntmSelezionaTutto;
	private JRadioButtonMenuItem rdbtnmntmNewRadioItem;
	private JRadioButtonMenuItem rdbtnmntmNewRadioItem_2;

	public EditorImpl() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 683, 436);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(final WindowEvent e) {
				if (level != null) {
					int input = JOptionPane.showConfirmDialog(null, "Salvare le modifiche apportate?", "Salvataggio modifiche", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
					if (input == JOptionPane.OK_OPTION) {
						save();
						c = true;
					} else if (input == JOptionPane.NO_OPTION) {
						c = true;
					}
				} else {
					c = true;
				}
			}
		});
		addMouseListener(new MouseAdapter() {
			public void mouseClicked(final MouseEvent e) {
				if (level != null) {
					allSelected = false;
					comboBox_1.setEnabled(true);
					comboBox_2.setEnabled(true);
				}
			}
		});

		MouseAdapter m = new MouseAdapter() {
			public void mouseClicked(final MouseEvent e) {
				if (e.getButton() == 3 || e.getButton() == 2) {
					toolsActions(false);
				}
			}

			public void mousePressed(final MouseEvent e) {
				startXm = e.getX();
				startYm = e.getY();
				button = e.getButton();
			}

			public void mouseMoved(final MouseEvent e) {
				mouseX = e.getX();
				mouseY = e.getY();
			}

			public void mouseDragged(final MouseEvent e) {
				mouseX = e.getX();
				mouseY = e.getY();
				if ((button == 3 || button == 2) && ((tool == Tool.POSIZIONAMENTO && (comboBox.getSelectedIndex() != -1 || comboBox_1.getSelectedIndex() != -1 || comboBox_2.getSelectedIndex() != -1))) || tool == Tool.CANCELLAZIONE) {
					dragging = true;
					toolsActions(true);
				} else if (button == 1) {
					mapMovement();
				}
			}

			public void mouseReleased(final MouseEvent e) {
				startX = -1;
				startY = -1;
				button = -1;
				if (dragging) {
					updateHistory();
					dragging = false;
				}
			}
		};
		canvas.addMouseListener(m);
		canvas.addMouseMotionListener(m);
		player = new Vector2Impl<Integer>(DIMENSION.getX() / 2, DIMENSION.getY() / 2);
		JMenuBar menuBar = new JMenuBar();

		setJMenuBar(menuBar);
		JMenu mnFile = new JMenu("File");
		menuBar.add(mnFile);
		JMenuItem mntmNuovo = new JMenuItem("Nuovo");
		mntmNuovo.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				JPanel myPanel = new JPanel();
				JSpinner field1 = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
				JSpinner field2 = new JSpinner(new SpinnerNumberModel(100, 50, 1000, 1));
				myPanel.add(new JLabel("Width"));
				myPanel.add(field1);
				myPanel.add(new JLabel("Height"));
				myPanel.add(field2);
				int input = JOptionPane.showConfirmDialog(null, myPanel, "Creazione livello", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (input == JOptionPane.OK_OPTION) {
					dimension.set((int) field1.getValue(), (int) field2.getValue());
					tiles = new int[dimension.getX() * dimension.getY()];
					mobsItems = new int[dimension.getX() * dimension.getY()];
					Arrays.fill(tiles, 0xFF000000);
					Arrays.fill(mobsItems, 0xFF000000);
					createLevel();
					updateHistory();
					enableComponents();
				}
			}
		});
		mnFile.add(mntmNuovo);
		JMenuItem mntmCarica = new JMenuItem("Carica");
		mntmCarica.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
				int input = j.showOpenDialog(null);
				if (input == JFileChooser.APPROVE_OPTION) {
					BufferedImage image;
					BufferedImage image1;
					try {
						image = ImageIO.read(EditorImpl.class.getResource("/levels/" + j.getSelectedFile().getName()));
						image1 = ImageIO.read(EditorImpl.class.getResource("/levels/mobs-items/" + j.getSelectedFile().getName()));
						dimension.set(image.getWidth(), image.getHeight());
						tiles = new int[dimension.getX() * dimension.getY()];
						mobsItems = new int[dimension.getX() * dimension.getY()];
						image.getRGB(0, 0, dimension.getX(), dimension.getY(), tiles, 0, dimension.getX());
						image1.getRGB(0, 0, dimension.getX(), dimension.getY(), mobsItems, 0, dimension.getX());
					} catch (IOException i) {
						i.printStackTrace();
					}
					createLevel();
					updateHistory();
					enableComponents();
					if (level.getPlayer() != null) {
						comboBox_1.removeItemAt(0);
						playerRemoved = 1;
					}
				}
			}
		});
		mnFile.add(mntmCarica);
		mntmSalva = new JMenuItem("Salva");
		mntmSalva.setEnabled(false);
		mntmSalva.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				save();
			}
		});
		mnFile.add(mntmSalva);
		JMenu mnNewMenu = new JMenu("Modifica");
		menuBar.add(mnNewMenu);
		mntmNewMenuItem = new JMenuItem("Annulla");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				if (ind > 0) {
					mntmNewMenuItem_1.setEnabled(true);
					ind1 = ind;
					ind--;
					tiles = Arrays.copyOf(tilesHistory.get(ind), tilesHistory.get(ind).length);
					level.setTiles(tiles);
					mobsItems = Arrays.copyOf(mobsItemsHistory.get(ind), mobsItemsHistory.get(ind).length);
					createLevel();
					if (ind == 0) {
						mntmNewMenuItem.setEnabled(false);
					}
					undo = true;
				}
			}
		});
		mntmNewMenuItem.setEnabled(false);
		mnNewMenu.add(mntmNewMenuItem);
		mntmNewMenuItem_1 = new JMenuItem("Ripeti");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				if (ind < tilesHistory.size()) {
					ind++;
					tiles = Arrays.copyOf(tilesHistory.get(ind), tilesHistory.get(ind).length);
					level.setTiles(tiles);
					mobsItems = Arrays.copyOf(mobsItemsHistory.get(ind), mobsItemsHistory.get(ind).length);
					createLevel();
					if (ind == tilesHistory.size() - 1) {
						mntmNewMenuItem_1.setEnabled(false);
					}
					undo = false;
				}
			}
		});
		mntmNewMenuItem_1.setEnabled(false);
		mnNewMenu.add(mntmNewMenuItem_1);
		mntmSelezionaTutto = new JMenuItem("Seleziona tutto");
		mntmSelezionaTutto.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				allSelected = true;
				comboBox_1.setSelectedIndex(-1);
				comboBox_1.setEnabled(false);
				comboBox_2.setSelectedIndex(-1);
				comboBox_2.setEnabled(false);
			}
		});
		mntmSelezionaTutto.setEnabled(false);
		mnNewMenu.add(mntmSelezionaTutto);
		JMenu mnNewMenu_1 = new JMenu("Strumenti");
		menuBar.add(mnNewMenu_1);
		rdbtnmntmNewRadioItem = new JRadioButtonMenuItem("Strumento di posizionamento");
		rdbtnmntmNewRadioItem.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				tool = Tool.POSIZIONAMENTO;
			}
		});
		rdbtnmntmNewRadioItem.setEnabled(false);
		mnNewMenu_1.add(rdbtnmntmNewRadioItem);
		rdbtnmntmNewRadioItem_2 = new JRadioButtonMenuItem("Strumento di cancellazione");
		rdbtnmntmNewRadioItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				tool = Tool.CANCELLAZIONE;
				comboBox.setSelectedIndex(-1);
				comboBox_1.setSelectedIndex(-1);
				comboBox_2.setSelectedIndex(-1);
			}
		});
		rdbtnmntmNewRadioItem_2.setEnabled(false);
		mnNewMenu_1.add(rdbtnmntmNewRadioItem_2);
		ButtonGroup b = new ButtonGroup();
		b.add(rdbtnmntmNewRadioItem);
		b.add(rdbtnmntmNewRadioItem_2);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		JLabel lblTiles = new JLabel("Tiles");
		lblTiles.setBounds(20, 186, 46, 14);
		contentPane.add(lblTiles);
		JLabel lblNemici = new JLabel("Mobs");
		lblNemici.setBounds(20, 211, 46, 14);
		contentPane.add(lblNemici);
		JLabel lblOggetti = new JLabel("Oggetti");
		lblOggetti.setBounds(20, 236, 46, 14);
		contentPane.add(lblOggetti);
		comboBox = new JComboBox<>();
		comboBox.setEnabled(false);
		comboBox.setBounds(74, 183, 92, 20);
		contentPane.add(comboBox);
		for (int i = 0; i < TileImpl.getTiles().size(); i++) {
			comboBox.addItem(TileImpl.getTiles().get(i).getName());
		}
		comboBox.setSelectedIndex(-1);
		comboBox_1 = new JComboBox<>();
		comboBox_1.setEnabled(false);
		comboBox_1.setBounds(74, 208, 92, 20);
		contentPane.add(comboBox_1);
		for (int i = 0; i < MobImpl.ENEMIES.length; i++) {
			comboBox_1.addItem(MobImpl.ENEMIES[i].name);
		}
		comboBox_1.setSelectedIndex(-1);
		comboBox_2 = new JComboBox<>();
		comboBox_2.setEnabled(false);
		comboBox_2.setBounds(74, 233, 92, 20);
		contentPane.add(comboBox_2);
		for (int i = 0; i < ItemImpl.ITEMS.length; i++) {
			comboBox_2.addItem(ItemImpl.ITEMS[i].name);
		}
		comboBox_2.setSelectedIndex(-1);
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				if (comboBox.getSelectedIndex() != -1) {
					if (comboBox.getSelectedIndex() != -1) {
						comboBox_1.setSelectedIndex(-1);
						comboBox_2.setSelectedIndex(-1);
						rdbtnmntmNewRadioItem.setSelected(true);
						tool = Tool.POSIZIONAMENTO;
						if (!allSelected) {
							comboBox_1.setEnabled(true);
							comboBox_2.setEnabled(true);
						}
					}
				}
			}
		});
		comboBox_1.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				if (comboBox_1.getSelectedIndex() != -1) {
					comboBox.setSelectedIndex(-1);
					comboBox_2.setSelectedIndex(-1);
					rdbtnmntmNewRadioItem.setSelected(true);
					tool = Tool.POSIZIONAMENTO;
					if (!allSelected) {
						comboBox_1.setEnabled(true);
						comboBox_2.setEnabled(true);
					}
				}

			}
		});
		comboBox_2.addActionListener(new ActionListener() {
			public void actionPerformed(final ActionEvent e) {
				if (comboBox_2.getSelectedIndex() != -1) {
					comboBox_1.setSelectedIndex(-1);
					comboBox.setSelectedIndex(-1);
					rdbtnmntmNewRadioItem.setSelected(true);
					tool = Tool.POSIZIONAMENTO;
					if (!allSelected) {
						comboBox_1.setEnabled(true);
						comboBox_2.setEnabled(true);
					}

				}
			}
		});
		canvas.setBounds(175, 10, 480, 360);
		contentPane.add(canvas);
		JLabel label = new JLabel("Luminosit\u00E0");
		label.setBounds(43, 11, 58, 14);
		contentPane.add(label);
		slider = new JSlider();
		slider.setEnabled(false);
		slider.setValue(21);
		slider.setMaximum(21);
		slider.setBounds(20, 37, 97, 26);
		contentPane.add(slider);
		JLabel label_1 = new JLabel("Velocit\u00E0 scorrimento");
		label_1.setBounds(20, 74, 97, 14);
		contentPane.add(label_1);
		slider_1 = new JSlider();
		slider_1.setEnabled(false);
		slider_1.setValue(5);
		slider_1.setMinimum(1);
		slider_1.setMaximum(10);
		slider_1.setBounds(20, 99, 97, 26);
		contentPane.add(slider_1);
		checkBox = new JCheckBox("  Griglia");
		checkBox.setEnabled(false);
		checkBox.setBounds(23, 142, 97, 23);
		contentPane.add(checkBox);
	}

	public void update() {
		if (level != null) {
			level.update((21 - slider.getValue()) * 10);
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
			Vector2<Integer> scroll = new Vector2Impl<>(player.getX() - ScreenImpl.getScreen().getDimension().getX() / 2, player.getY() - ScreenImpl.getScreen().getDimension().getY() / 2);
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
			g.drawImage(image, 0, 0, canvas.getWidth(), canvas.getHeight(), null);
			if (checkBox.isSelected()) {
				for (int i = 0; i < DIMENSION.getX() / TileImpl.TILE_SIZE + 1; i++) {
					g.drawLine(i * TileImpl.TILE_SIZE * SCALE - (Math.abs(DIMENSION.getX() * SCALE / 2 - player.getX() * SCALE) % (TileImpl.TILE_SIZE * SCALE)), 0, i * TileImpl.TILE_SIZE * SCALE - (Math.abs(DIMENSION.getX() * SCALE / 2 - player.getX() * SCALE) % (TileImpl.TILE_SIZE * SCALE)), DIMENSION.getY() * SCALE);
				}
				for (int i = 0; i < DIMENSION.getY() / TileImpl.TILE_SIZE + 1; i++) {
					g.drawLine(0, i * TileImpl.TILE_SIZE * SCALE - (Math.abs(DIMENSION.getY() * SCALE / 2 - player.getY() * SCALE) % (TileImpl.TILE_SIZE * SCALE)), dimension.getX() * SCALE, i * TileImpl.TILE_SIZE * SCALE - (Math.abs(DIMENSION.getY() * SCALE / 2 - player.getY() * SCALE) % (TileImpl.TILE_SIZE * SCALE)));
				}
			}
			g.dispose();
			bs.show();
		}
		if (c) {
			if (bs != null)
				bs.dispose();
			if (g != null)
				g.dispose();
			dispose();
			Game.setEnable(true);
		}
	}

	public void createLevel() {
		level = new LevelImpl(tiles, mobsItems, dimension);
	}

	public void enableComponents() {
		comboBox.setEnabled(true);
		comboBox_1.setEnabled(true);
		comboBox_2.setEnabled(true);
		slider.setEnabled(true);
		slider_1.setEnabled(true);
		checkBox.setEnabled(true);
		mntmSalva.setEnabled(true);
		mntmSelezionaTutto.setEnabled(true);
		rdbtnmntmNewRadioItem.setEnabled(true);
		rdbtnmntmNewRadioItem.setSelected(true);
		rdbtnmntmNewRadioItem_2.setEnabled(true);
	}

	public void updateHistory() {
		tilesHistory.add(Arrays.copyOf(tiles, tiles.length));
		mobsItemsHistory.add(Arrays.copyOf(mobsItems, mobsItems.length));
		ind++;
		if (ind > 0)
			mntmNewMenuItem.setEnabled(true);
		if (undo) {
			mntmNewMenuItem_1.setEnabled(false);
			tilesHistory.removeAll(tilesHistory.subList(ind1, ind1 + tilesHistory.size() - ind - 1));
			mobsItemsHistory.removeAll(mobsItemsHistory.subList(ind1, ind1 + mobsItemsHistory.size() - ind - 1));
		}
	}

	public void save() {
		if (level.getPlayer() == null) {
			JOptionPane.showMessageDialog(null, "Nel livello non è presente un player, inseriscilo prima di continuare", "Errore di salvataggio", JOptionPane.WARNING_MESSAGE);
		} else {
			JFileChooser j = new JFileChooser(System.getProperty("user.dir") + "/res/levels");
			int input = j.showSaveDialog(null);
			if (input == JFileChooser.APPROVE_OPTION) {
				BufferedImage image = new BufferedImage(dimension.getX(), dimension.getY(), BufferedImage.TYPE_INT_ARGB);
				BufferedImage image1 = new BufferedImage(dimension.getX(), dimension.getY(), BufferedImage.TYPE_INT_ARGB);
				for (int y = 0; y < dimension.getY(); y++) {
					for (int x = 0; x < dimension.getX(); x++) {
						int argb = tiles[x + y * dimension.getX()];
						int argb1 = mobsItems[x + y * dimension.getX()];
						image.setRGB(x, y, argb);
						image1.setRGB(x, y, argb1);
					}
				}
				try {
					ImageIO.write(image, "png", j.getSelectedFile());
					ImageIO.write(image1, "png", new File(System.getProperty("user.dir") + "/res/levels/mobs-items/" + j.getSelectedFile().getName()));
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
		}
	}

	private void toolsActions(final boolean dragging) {
		int[] tilesCopy = tiles.clone();
		int[] mobsItemsCopy = mobsItems.clone();
		if (tool == Tool.POSIZIONAMENTO) {
			if (comboBox.getSelectedIndex() != -1) {
				if (allSelected) {
					Arrays.fill(tiles, TileImpl.getTiles().get(comboBox.getSelectedIndex()).levelColor);
					level.setTiles(tiles);
					allSelected = false;
				} else {
					tiles[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] = TileImpl.getTiles().get(comboBox.getSelectedIndex()).levelColor;
					level.setTiles(tiles);
				}
			} else if (comboBox_1.getSelectedIndex() != -1) {
				mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] = MobImpl.ENEMIES[comboBox_1.getSelectedIndex() + playerRemoved].levelColor;
				createLevel();
				if (MobImpl.ENEMIES[comboBox_1.getSelectedIndex() + playerRemoved] instanceof Player) {
					comboBox_1.removeItemAt(0);
					comboBox_1.setSelectedIndex(-1);
					playerRemoved = 1;
				}
			} else if (comboBox_2.getSelectedIndex() != -1) {
				mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] = ItemImpl.ITEMS[comboBox_2.getSelectedIndex()].levelColor;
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
					if (mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] == MobImpl.ENEMIES[i].levelColor) {
						b = true;
					}
				}
				for (int i = 0; i < ItemImpl.ITEMS.length; i++) {
					if (mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] == ItemImpl.ITEMS[i].levelColor) {
						b = true;
					}
				}
				if (b) {
					if (mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] == MobImpl.ENEMIES[0].levelColor) {
						ArrayList<String> options = new ArrayList<>();
						for (int i = 0; i < comboBox_1.getItemCount(); i++) {
							options.add(comboBox_1.getItemAt(i));
						}
						comboBox_1.removeAllItems();
						comboBox_1.addItem("Player");
						for (String s : options) {
							comboBox_1.addItem(s);
						}
						comboBox_1.setSelectedIndex(-1);
						playerRemoved = 0;
					}
					mobsItems[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] = 0xFF000000;
					createLevel();
				} else {
					tiles[(player.getX() + (mouseX / SCALE - DIMENSION.getX() / 2)) / TileImpl.TILE_SIZE + ((player.getY() + (mouseY / SCALE - DIMENSION.getY() / 2)) / TileImpl.TILE_SIZE) * dimension.getX()] = 0xFF000000;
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

	private void mapMovement() {
		if (startX == -1 && startY == -1) {
			startX = player.getX();
			startY = player.getY();
		}
		if (mouseX < startXm) {
			player.setX((int) (startX + Math.abs(startXm - mouseX) * (slider_1.getValue() / 10.0)));
		} else if (mouseX > startXm) {
			player.setX((int) (startX - Math.abs(startXm - mouseX) * (slider_1.getValue() / 10.0)));
		}
		if (mouseY < startYm) {
			player.setY((int) (startY + Math.abs(startYm - mouseY) * (slider_1.getValue() / 10.0)));
		} else if (mouseY > startYm) {
			player.setY((int) (startY - Math.abs(startYm - mouseY) * (slider_1.getValue() / 10.0)));
		}
		if (player.getX() < DIMENSION.getX() / 2)
			player.setX(DIMENSION.getX() / 2);
		else if (player.getX() > dimension.getX() * TileImpl.TILE_SIZE - DIMENSION.getX() / 2)
			player.setX(dimension.getX() * TileImpl.TILE_SIZE - DIMENSION.getX() / 2);
		if (player.getY() < DIMENSION.getY() / 2)
			player.setY(DIMENSION.getY() / 2);
		else if (player.getY() > dimension.getY() * TileImpl.TILE_SIZE - DIMENSION.getY() / 2)
			player.setY(dimension.getY() * TileImpl.TILE_SIZE - DIMENSION.getY() / 2);
	}
}
