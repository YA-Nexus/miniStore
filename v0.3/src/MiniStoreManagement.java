import java.sql.*;

import java.util.*;

public class MiniStoreManagement {
    private Connection conn;
    
    public static void main(String[] args) { //Connection data Database
        final String url = "jdbc:oracle:thin:@//localhost:1521/MF19";
        final String user = "mf_manager";
        final String password = "mf_manager";
        
        try {
            MiniStoreManagement miniStoreManagement = new MiniStoreManagement(url, user, password);
            miniStoreManagement.startMiniStoreManagement();                     

        } catch (SQLException e) {
        	System.out.println("Verbindung zur Datenbank konnte nicht hergestellt werden: " + e.getMessage());
            return;
        }
    }
    
    // Constructor that initializes the connection to the database
    public MiniStoreManagement(String url, String user, String password) throws SQLException {
        this.conn = DriverManager.getConnection(url, user, password);
        new MiniStoreController(conn);
        System.out.println("Verbunden!");
        System.out.println("Willkommen zum MiniStore!"); 
    }

    public void startMiniStoreManagement() throws SQLException {
        Scanner sc = new Scanner(System.in);
        MiniStoreController storeController;

        try {
            storeController = new MiniStoreController(conn);
            while (true) {
                System.out.println("");
                System.out.println("Was möchten Sie tun?");
                System.out.println("1. Waren anzeigen");
                System.out.println("2. Stornierte Waren anzeigen");
                System.out.println("3. Verfügbare Waren anzeigen");
                System.out.println("4. Waren hinzufügen");
                System.out.println("5. Waren stornieren");
                System.out.println("6. Waren reaktivieren");
                System.out.println("123. Warenverwaltung herunterfahren");

                int choice = sc.nextInt();
            
                if (choice == 123) {
                    System.out.println("Warenverwaltung wird heruntergefahren...");
                    break;                  
                } 
            
                switch (choice) {
                    case 1:
                        List<Article> allArticles = storeController.getAllArticles(); 
                        for (Article articles : allArticles) {
                            System.out.println(articles.toString());                           
                        }
                        break;
                    case 2:
                        List<Article> canceledArticles = storeController.getCanceledArticles(); 
                        for (Article articles : canceledArticles) {
                            System.out.println(articles.toString());
                        }
                        break; 
                    case 3:
                        List<Article> availableArticles = storeController.getAvailableArticles(); 
                        for (Article articles : availableArticles) {
                            System.out.println(articles.toString());
                        }
                        break;
                    case 4:
                        storeController.addArticles(sc);
                        break;
                    case 5:
                        storeController.cancelArticles(sc);
                        break;
                    case 6:
                        storeController.reactivateArticles(sc);
                        break;
                    default:
                        System.out.println("Ungueltige Eingabe. Bitte erneut versuchen.");
                        break;
                }
            }
        } catch (SQLException e) {
            System.out.println("Ein Datenbankfehler ist aufgetreten: " + e.getMessage());
        } finally {
            sc.close();
            //conn.commit(); // Auto-Commit bereits aktiviert siehe https://www.ibm.com/docs/en/i/7.4?topic=transactions-jdbc-auto-commit-mode
        }
    }
}

