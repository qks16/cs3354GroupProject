package edu.txst.project;

/**
 * A class to manage the game engine logic. It provides methods to handle player movement, win conditions, and key collection.
 */
public class GameEngine {
	private Board board;
	private int playerRow;
	private int playerCol;
	private int coins;

	private int exitRow;
	private int exitCol;

	private int keyRow = -1;
	private int keyCol = -1;

	// Cell Type Constants
	private static final int FLOOR = 0;
	private static final int WALL = 1;
	private static final int COIN = 2;
	private static final int KEY = 3;
	private static final int CHEST = 4;
	private static final int EXIT = 5;
	private static final int PLAYER = 6;

	/**
	 * Constructor for the GameEngine. It initializes the game engine with the provided board and locates the player, exit, and key positions.
	 * 
	 * @param board The game board.
	 */
	public GameEngine(Board board) {
		this.board = board;
		findPlayer();
		findExit();
		findKey();
	}

	/**
	 * Checks if the player has reached the exit position.
	 * 
	 * @return true if the player is at the exit position, false otherwise.
	 */
	public boolean playerWins() {
		return playerRow == exitRow && playerCol == exitCol; //win condition bug: fixed
	}

	/**
	 * Checks if the player has the key for the current level based on if their current position is the same as the key's position.
	 * if so, it sets the keyInfo to true.
	 * 
	 * @return true if the player has the key by reaching the key position, false otherwise.
	 */
	public boolean playerHasKey() {
		if (playerRow == keyRow && playerCol == keyCol) {
			board.keyInfo.setKeyInfo(true);
			return true;
		}
		return false;
	}

	/**
	 * scans through the boards grid to find the player's position and saves the position by updating playerRow and playerCol.
	 */
	private void findPlayer() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == PLAYER) {
					playerRow = r;
					playerCol = c;
					return;
				}
			}
		}
	}

	/**
	 * scans through the boards grid to find the exit's position and saves the position by updating exitRow and exitCol.
	 */
	private void findExit() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == EXIT) {
					exitRow = r;
					exitCol = c;
					return;
				}
			}
		}
	}

	/**
	 * scans through the boards grid to find the key's position and saves the position by updating keyRow and keyCol.
	 */
	private void findKey() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == KEY) {
					keyRow = r;
					keyCol = c;
					return;
				}
			}
		}
	}

	/**
	 * Attempts to move the player.
	 * 
	 * @param dRow Change in row (-1, 0, 1)
	 * @param dCol Change in column (-1, 0, 1)
	 */
	public void movePlayer(int dRow, int dCol) {
		int targetRow = playerRow + dRow;
		int targetCol = playerCol + dCol;
		int targetCell = board.getCell(targetRow, targetCol);

		// Check for Walls or Out of Bounds
		if (targetCell == WALL || targetCell == -1 || (targetCell == CHEST && !board.keyInfo.hasKey())) {
			return; // Movement blocked
		}
		if (targetCell == COIN)
		{
			coins++;
		}else if (targetCell == CHEST) 
		{
			coins += 3;
		}else if (targetCell == KEY) {
			board.keyInfo.setKeyInfo(true);
		}
		// Move the Player
		// Current position becomes Floor (or Goal if player was standing on one)
		// Note: For simplicity, this engine assumes player replaces the cell.
		// If you want "Player on Goal", you'd add a 6th constant.
		board.setCell(playerRow, playerCol, FLOOR);
		playerRow = targetRow;
		playerCol = targetCol;
		board.setCell(playerRow, playerCol, PLAYER);

		board.stepCounter.increaseSteps(); // Increment step counter

	}
	/** @return Coins collected during this level, including chest rewards. */
	public int getCoins() {
   		 return coins;
	}

	/** @return Five points per coin minus one point per successful step. */
	public int getScore() {
   		 return coins * 5 - getStepCounterSteps();
	}

	/**
	 * Returns the current number of steps taken by the player tracked by the board's step counter class object.
	 * 
	 * @return The number of steps taken as listed by the board's step counter class object.
	 */
	public int getStepCounterSteps() {
		return board.stepCounter.getSteps();
	}

	/**
	 * Returns whether the player has the key or not based on the board's key info class object.
	 * 
	 * @return true if the player has the key, false otherwise. as listed by the board's key info class object.
	 */
	public boolean getkeyInfo() {
		return board.keyInfo.hasKey();
	}

}
