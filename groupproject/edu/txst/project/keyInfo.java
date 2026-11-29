package edu.txst.project;

/**
 * A class to manage key information for the game.
 */
public class keyInfo {
    private boolean hasKey;

    /**
     * Constructor to initialize the key information.
     */
    public keyInfo() {
        this.hasKey = false;
    }

    /**
     * Checks if the player has the key.
     *
     * @return true if the player has the key, false otherwise.
     */
    public boolean hasKey() {
        return hasKey;
    }

    /**
     * Sets the key information for the player.
     *
     * @param hasKey true if the player has the key, false otherwise.
     */
    public void setKeyInfo(boolean hasKey) {
        this.hasKey = hasKey;
    }

    /**
     * Resets the key information for the player.
     */
    public void resetKeyInfo() {
        this.hasKey = false;
    }
}
