public class ArticleBase /* Basisclass */{
    private boolean isSoftware = false;
    private boolean isHardware = false; 

    // Getter für isSoftware
    public boolean isSoftware() {
        return isSoftware;
    }

    // Setter für isSoftware
    public void setSoftware(boolean isSoftware) {
        this.isSoftware = isSoftware;
        if (isSoftware) {
            this.isHardware = false; // Securing that its either Hard- or Software
        }
    }

    // Getter für isHardware
    public boolean isHardware() {
        return isHardware;
    }

    // Setter für isHardware
    public void setHardware(boolean isHardware) {
        this.isHardware = isHardware;
        if (isHardware) {
            this.isSoftware = false; // Securing that its either Hard- or Software
        }
    }
}
