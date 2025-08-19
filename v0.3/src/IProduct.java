public interface IProduct {    
    int getArticleID();
    String getName();
    String getDescription();
    int getAmount();
    String getStorageLocation();
    Status getStatus();  // Status as Objekt -> Relation to Status-Entity in Database

    void setArticleID(int _articleID);
    void setName(String _name);
    void setDescription(String _description);
    void setAmount(int _amount);
    void setStorageLocation(String _storageLocation);
    void setStatus(Status _status);  
}
