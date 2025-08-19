public class Article extends ArticleBase implements IProduct {
    private int articleID;
    private String name;
    private String description;
    private int amount;
    private String storageLocation;
    private Status status;  // Status-Attribute as Objekt

    // Getter and Setter for Article-Attributes
    public int getArticleID() {
        return articleID;
    }

    public void setArticleID(int articleID) {
        this.articleID = articleID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    } 

    public void setDescription(String description) {
        this.description = description;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public Status getStatus() {  
        return status;
    }

    public void setStatus(Status status) {  
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Artikel_ID = " + getArticleID() +
                ", Name = " + getName() +
                ", Beschreibung = '" + getDescription() + "'" +
                ", Menge = " + getAmount() +
                ", Lagerort = " + getStorageLocation() +
                ", Status = " + (status != null ? status.toString() : "unbekannt") + /*Test if status is null first -> based on that, output either toString() or "unknown"*/  
                ", Typ = " + (isSoftware() ? "Software" : //if Software -> "Software"
                              isHardware() ? "Hardware" : //elseif Hardware -> "Hardware"
                              "Unbekannt"); //else "Unbekannt"
    }
}
