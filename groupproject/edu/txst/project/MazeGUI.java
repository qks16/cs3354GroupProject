package edu.txst.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;

/**
 * A class to create the graphical user interface for the maze game. It handles rendering the game board, displaying player information, and managing user input.
 */
public class MazeGUI extends JFrame {
	private Board originalBoard;
	private Board currentBoard;
	private GameEngine engine;
	private GamePanel gamePanel;
	private InfoPanel infoPanel;
	private JMenuItem resetItem;
	private int stepCounter;

	/**
	 * Constructor for the MazeGUI. It initializes the GUI components, sets up the game panel and info panel, and handles keyboard input for player movement.
	 */
	public MazeGUI() {
		setTitle("16-Bit Maze");
		setSize(640, 480); // Adjusted for 10x5 grid with scaling
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		initMenu();

		infoPanel = new InfoPanel();
		gamePanel = new GamePanel();
		add(infoPanel, BorderLayout.NORTH);
		add(gamePanel, BorderLayout.CENTER);


		// Handle Keyboard Input
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (engine == null)
					return;

				switch (e.getKeyCode()) {
					case KeyEvent.VK_UP -> {engine.movePlayer(-1, 0); infoPanel.setInfoSteps(engine.getStepCounterSteps());}
					case KeyEvent.VK_DOWN -> {engine.movePlayer(1, 0); infoPanel.setInfoSteps(engine.getStepCounterSteps());}
					case KeyEvent.VK_LEFT -> {engine.movePlayer(0, -1); infoPanel.setInfoSteps(engine.getStepCounterSteps());}
					case KeyEvent.VK_RIGHT -> {engine.movePlayer(0, 1); infoPanel.setInfoSteps(engine.getStepCounterSteps()); }
				}
				gamePanel.repaint();

				// Check for victory
				if (engine.playerWins()) {
					JOptionPane.showMessageDialog(MazeGUI.this,
							"Congratulations! You found the exit.\nYour got "
									+ infoPanel.getInfoSteps() * 1 + infoPanel.getInfoCoins()
									+ "points",
							"Level Complete", JOptionPane.INFORMATION_MESSAGE);

					// Optional: Disable engine to prevent movement after win
					engine = null;
					resetItem.setEnabled(false);
				}

				// Check for key collection
				if(engine.playerHasKey()) {
					infoPanel.setInfoKey(engine.getkeyInfo());
				}
			}
		});
	}

	private void initMenu() {
		JMenuBar menuBar = new JMenuBar();
		JMenu gameMenu = new JMenu("Game");

		JMenuItem openItem = new JMenuItem("Open");
		resetItem = new JMenuItem("Reset");
		resetItem.setEnabled(false); // Disabled by default

		openItem.addActionListener(e -> openFile());
		resetItem.addActionListener(e -> resetGame());

		gameMenu.add(openItem);
		gameMenu.add(resetItem);
		menuBar.add(gameMenu);
		setJMenuBar(menuBar);
	}

	private void openFile() {
		JFileChooser fileChooser = new JFileChooser(System.getProperty("user.dir"));
		int result = fileChooser.showOpenDialog(this);

		if (result == JFileChooser.APPROVE_OPTION) {
			File selectedFile = fileChooser.getSelectedFile();
			CSVBoardLoader loader = new CSVBoardLoader();

			// Load and Store
			originalBoard = loader.load(selectedFile.getAbsolutePath());
			currentBoard = originalBoard.clone();
			engine = new GameEngine(currentBoard);

			resetItem.setEnabled(true);
			gamePanel.setBoard(currentBoard);
			gamePanel.repaint();
			infoPanel.setInfoKey(false);
		}
	}

	private void resetGame() {
		if (originalBoard != null) {
			currentBoard = originalBoard.clone();
			engine = new GameEngine(currentBoard);
			gamePanel.setBoard(currentBoard);
			gamePanel.repaint();
			infoPanel.setInfoKey(false);
		}
	}

	/**
	 * Inner class for information panel. it displays the number of steps taken, coins collected, and whether the player has the key at the top of the window.
	 */
	private class InfoPanel extends JPanel {
		private JLabel infoSteps;
		private JLabel infoCoins;
		private JLabel infoKey;

		/**
		 * Constructor for the InfoPanel. It initializes the labels for steps, coins, and key status.
		 */
		public InfoPanel() {
			this.setLayout(new FlowLayout());
			this.add(new JLabel("Steps: "));
			// infoRemainingSteps is a label which value can be changed using its method
			// called
			// setText
			infoSteps = new JLabel("0");
			this.add(infoSteps);
			this.add(new JLabel("Coins: "));
			// infoCoins is a label which value can be changed using its method called
			// setText
			infoCoins = new JLabel("0");
			this.add(infoCoins);
			infoKey = new JLabel(" ");
			this.add(infoKey);
		}

		/**
		 * Sets the number of steps taken by the player shown in the info panel.
		 *
		 * @param remainingSteps The number of steps taken.
		 */
		public void setInfoSteps(int remainingSteps) {
			this.infoSteps.setText(Integer.toString(remainingSteps));
		}

		/**
		 * Returns the number of steps taken by the player shown in the info panel.
		 *
		 * @return The number of steps taken.
		 */
		public int getInfoSteps() {
			return Integer.parseInt(this.infoSteps.getText());
		}

		/**
		 * Sets the number of coins collected by the player shown in the info panel.
		 *
		 * @param infoCoins The number of coins collected.
		 */
		public void setInfoCoins(int infoCoins) {
			this.infoCoins.setText(Integer.toString(infoCoins));
		}

		/**
		 * Returns the number of coins collected by the player shown in the info panel.
		 *
		 * @return The number of coins collected.
		 */
		public int getInfoCoins() {
			return Integer.parseInt(this.infoCoins.getText());
		}

		/**
		 * Sets the key information to be shown for the player. If the player has the key, it displays "Key"; otherwise, it displays a blank space.
		 *
		 * @param hasKey true if the player has the key, false otherwise.
		 */
		public void setInfoKey(boolean hasKey) {
			if (hasKey) {
				this.infoKey.setText("Key");
			}
			else {
				this.infoKey.setText(" ");
			}
		}
	}

	/**
	 * Inner class for custom rendering. It draws the game board based on the current state of the board, using different colors to represent different types of tiles (e.g., floor, wall, coin, chest, key, exit, player).
	 */
	private class GamePanel extends JPanel {
		private Board board;
		private final int TILE_SIZE = 64; // Scale up for visibility

		/**
		 * Sets the current board to be rendered in the game panel.
		 *
		 * @param board The current game board.
		 */
		public void setBoard(Board board) {
			this.board = board;
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (board == null)
				return;

			for (int r = 0; r < 6; r++) {
				for (int c = 0; c < 10; c++) {
					int cell = board.getCell(r, c);
					drawTile(g, cell, c * TILE_SIZE, r * TILE_SIZE);
				}
			}
		}

		private void drawTile(Graphics g, int type, int x, int y) {
			// Placeholder colors until you link the sprite loading logic
			switch (type) {
				case 0 -> g.setColor(Color.LIGHT_GRAY); // Floor
				case 1 -> g.setColor(Color.DARK_GRAY); // Wall
				case 2 -> g.setColor(Color.YELLOW); // Coin
				case 3 -> g.setColor(Color.GREEN); // Chest
				case 4 -> g.setColor(Color.ORANGE); // Key
				case 5 -> g.setColor(Color.MAGENTA); // Exit
				case 6 -> g.setColor(Color.BLUE); // Player
				default -> g.setColor(Color.BLACK);
			}
			g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
			g.setColor(Color.WHITE);
			g.drawRect(x, y, TILE_SIZE, TILE_SIZE); // Grid lines
		}
	}

/**
	 * Main method to launch the MazeGUI application. It creates an instance of MazeGUI and makes it visible.
	 *
	 * @param args Command-line arguments (not used).
	 */
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MazeGUI().setVisible(true));
	}
}
