package edu.txst.project;

public class keyInfo {
    private boolean hasKey;

    public keyInfo() {
        this.hasKey = false;
    }

    public boolean hasKey() {
        return hasKey;
    }

    public void setKeyInfo(boolean hasKey) {
        this.hasKey = hasKey;
    }

    public void resetKeyInfo() {
        this.hasKey = false;
    }
}
