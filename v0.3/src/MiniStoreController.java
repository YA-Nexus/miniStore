import java.sql.*;
import java.util.*;

public class MiniStoreController {
    Scanner sc = new Scanner(System.in);
    private Connection conn;

    public MiniStoreController(Connection conn) {
        this.conn = conn;
    }

    // List all products 
    public List<Article> getAllArticles() throws SQLException {
        List<Article> articleList = new ArrayList<>();
        String sql = "SELECT * FROM YA_Articles ORDER BY Article_ID"; 
    
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
    
            while (rs.next()) {
                Article article = new Article(); 
                article.setArticleID(rs.getInt("Article_ID"));
                article.setName(rs.getString("Name"));
                article.setDescription(rs.getString("Description"));
                article.setAmount(rs.getInt("Amount"));
                article.setStorageLocation(rs.getString("Storage_Location"));
    
                // Status ID from Resultset
                int statusID = rs.getInt("Status_ID");
    
                // Creating the Status object based on the ID
                Status status = (statusID == 1) ? new Status(1, "verfügbar") :
                                (statusID == 2) ? new Status(2, "storniert") :
                                                  new Status(statusID, "unbekannt"); // Fallback for unknown IDs

                article.setStatus(status);

                // Article Type
                String type = rs.getString("Type");
                if (type.equalsIgnoreCase("Software")) {
                    article.setSoftware(true);
                } else if (type.equalsIgnoreCase("Hardware")) {
                    article.setHardware(true);
                }

                articleList.add(article);
            }
        }
        return articleList;
    }

    // List all canceled products 
    public List<Article> getCanceledArticles() throws SQLException {
        List<Article> articleList = new ArrayList<>();
        String sql = "SELECT * FROM YA_Articles WHERE Status_ID = 2 ORDER BY Article_ID";
    
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
    
            while (rs.next()) {
                Article article = new Article();
                article.setArticleID(rs.getInt("Article_ID"));
                article.setName(rs.getString("Name"));
                article.setDescription(rs.getString("Description"));
                article.setAmount(rs.getInt("Amount"));
                article.setStorageLocation(rs.getString("Storage_Location"));
    
                // Status-object with status 2 which equals to canceled
                Status status = new Status(2, "storniert");
                article.setStatus(status);

                // Article Type
                String type = rs.getString("Type");
                if (type.equalsIgnoreCase("Software")) {
                    article.setSoftware(true);
                } else if (type.equalsIgnoreCase("Hardware")) {
                    article.setHardware(true);
                }
    
                articleList.add(article);
            }
        }
        return articleList;
    }
    

    // List available products 
    public List<Article> getAvailableArticles() throws SQLException {
        List<Article> articleList = new ArrayList<>();
        String sql = "SELECT * FROM YA_Articles WHERE Status_ID = 1 ORDER BY Article_ID";
    
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
    
            while (rs.next()) {
                Article article = new Article();
                article.setArticleID(rs.getInt("Article_ID"));
                article.setName(rs.getString("Name"));
                article.setDescription(rs.getString("Description"));
                article.setAmount(rs.getInt("Amount"));
                article.setStorageLocation(rs.getString("Storage_Location"));
    
                // Status-object with ID 1 which equals to available
                Status status = new Status(1, "verfügbar");
                article.setStatus(status);

                // Article Type
                String type = rs.getString("Type");
                if (type.equalsIgnoreCase("Software")) {
                    article.setSoftware(true);
                } else if (type.equalsIgnoreCase("Hardware")) {
                    article.setHardware(true);
                }
    
                articleList.add(article);
            }
        }
        return articleList;
    }
    
    // Add - input 
    public Article addArticles(Scanner sc) throws SQLException {
        System.out.println("Bitte geben Sie die nötigen Daten für das Hinzufügen von Waren ein:");
    
        // Articlename
        String[] nameHolder = new String[1];
        if (!errorName(sc, nameHolder)) {
            return null;
        }
        String name = nameHolder[0];
    
        // Description
        System.out.println("Bitte geben Sie eine Beschreibung zu dem Produkt an:");
        sc.nextLine();  // Consumes the newline left after the last next() call.
        String description = sc.nextLine();
    
        // Amount
        int[] amountHolder = new int[1];
        if (!errorAmount(sc, amountHolder)) {
            return null;
        }
        int amount = amountHolder[0];
        sc.nextLine();
    
        // Storage location
        String[] storageLocationHolder = new String[1];
        if (!errorStorageLocation(sc, storageLocationHolder)) {
            return null;
        }
        String storageLocation = storageLocationHolder[0];
    
        // Article Type (Software or Hardware)    
        System.out.print("Handelt es sich um eine Software? (ja/nein): ");
        boolean isSoftware = sc.nextLine().equalsIgnoreCase("ja");

        // Status
        Status status = (amount > 0) ? new Status(1, "verfügbar") : new Status(2, "storniert");
    
        Article newArticle = new Article(); 
        newArticle.setName(name);
        newArticle.setDescription(description);
        newArticle.setAmount(amount);
        newArticle.setStorageLocation(storageLocation);
        newArticle.setStatus(status); 
        if (isSoftware) {
            newArticle.setSoftware(true);
        } else {
            newArticle.setHardware(true);
        }
    
        insertNewArticles(conn, newArticle);
        return newArticle;
    }

    // Add - Insert 
    public void insertNewArticles(Connection conn, Article articles) throws SQLException {
        String sql = "INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (seq_articles.NEXTVAL, ?, ?, ?, ?, ?, ?)";
    
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, articles.getName());
            stmt.setString(2, articles.getDescription());
            stmt.setInt(3, articles.getAmount());
            stmt.setString(4, articles.getStorageLocation());
            
            Status status = articles.getStatus();
            if (status != null) {
                int statusID = status.getId();
                stmt.setInt(5, statusID);
            } else {
                // If status is null / unavailable
                throw new SQLException("Status ist null / nicht verfügbar");
            }

            stmt.setString(6, articles.isSoftware() ? "Software" : "Hardware");
    
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Artikel erfolgreich eingefügt!");
            } else {
                System.out.println("Fehler beim Einfügen des Artikels.");
            }
        }
    }

    // Cancel products 
    public void cancelArticles(Scanner sc) throws SQLException {
        List<Article> availableArticles = getAvailableArticles();
        for (Article articles : availableArticles) {
            System.out.println(articles.toString());
        }
        System.out.print("Bitte geben Sie die Artikel-ID ein, die Sie stornieren möchten: ");
        int articleID = sc.nextInt();
    
        String sql = "UPDATE YA_Articles SET Status_ID = 2 WHERE Article_ID = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, articleID);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Artikel mit ID " + articleID + " wurde erfolgreich storniert.");
            } else {
                System.out.println("Fehler: Artikel mit ID " + articleID + " konnte nicht gefunden oder storniert werden.");
            }
        }
    }
    
    // Reactivate products 
    public void reactivateArticles(Scanner sc) throws SQLException {
        List<Article> canceledArticles = getCanceledArticles();
        for (Article articles : canceledArticles) {
            System.out.println(articles.toString());
        }
        System.out.print("Bitte geben Sie die Artikel-ID ein, die Sie reaktivieren möchten: ");
        int articlesID = sc.nextInt();
    
        String sql = "UPDATE YA_Articles SET Status_ID = 1 WHERE Article_ID = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, articlesID);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Artikel mit ID " + articlesID + " wurde erfolgreich verfügbar gemacht.");
            } else {
                System.out.println("Fehler: Artikel mit ID " + articlesID + " konnte nicht gefunden oder verfügbar gemacht werden.");
            }
        }
    }
    
    // Error-Handling
    // Articlename
    public boolean errorName(Scanner sc, String[] nameHolder) { 
    	//Test case 1: Enter a valid name (e.g., "Table" or "Computer").
        //Test case 2: Enter an invalid name (e.g., with numbers "Table123" or with special characters "Computer!"). 
    	System.out.print("Name: ");
        nameHolder[0] = sc.next();

        if (nameHolder[0].length() <= 2 || nameHolder[0].length() > 50) {
            System.out.println("Fehler: Namen duerfen nicht kuerzer als 2 oder laenger als 50 Buchstaben sein.");
            return false;
        } else if (!nameHolder[0].matches("[a-zA-Z]+")) {
            System.out.println("Fehler: Der Name darf nur Buchstaben enthalten.");
            return false;
        }
        return true; // Name is valid
    } 

    // Amount
    public boolean errorAmount(Scanner sc, int[] amountHolder) {
        //Test case 1: Enter a valid amount (e.g., "10" or "0").
        //Test case 2: Enter an invalid amount (e.g., negative numbers like "-1")
        System.out.print("Menge: ");
        
        if (sc.hasNextInt()) {
            amountHolder[0] = sc.nextInt();
            
            if (amountHolder[0] < 0) { // Amount can't be negative
                System.out.println("Fehler: Die Menge darf nicht negativ sein.");
                return false;
            }
        } else {
            System.out.println("Fehler: Die Menge muss eine gültige Zahl sein.");
            sc.next(); // Consume invalid input
            return false;
        }

        return true; // Amount is valid
    }

    // Storage location
    public boolean errorStorageLocation(Scanner sc, String[] storageLocationHolder) {
        //Test case 1: Enter a valid storage location (e.g., "Donaueschingen", "Room 101", or "Warehouse A").
        //Test case 2: Enter an invalid storage location (e.g., with special characters "#Warehouse!" or only numbers "12345").
        System.out.print("Lagerort: ");
        storageLocationHolder[0] = sc.nextLine();

        if (storageLocationHolder[0].length() < 3 || storageLocationHolder[0].length() > 50) {
            System.out.println("Fehler: Der Lagerort muss zwischen 3 und 50 Zeichen lang sein.");
            return false;
        } else if (!storageLocationHolder[0].matches("[a-zA-Z0-9 ]+")) {
            System.out.println("Fehler: Der Lagerort darf nur Buchstaben, Ziffern und Leerzeichen enthalten.");
            return false;
        }
        return true; // Storage location is valid
    }
}
