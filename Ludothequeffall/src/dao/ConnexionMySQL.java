package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionMySQL {

    private static final String URL      = "jdbc:mysql://localhost:3306/ludotheque_fatou?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER     = "root";
    private static final String PASSWORD = "";

    // UNE SEULE connexion pour toute l'application
    private static Connection connexion = null;

    // Constructeur prive : personne ne peut instancier cette classe
    private ConnexionMySQL() {}

    public static Connection getConnexion() {
        if (connexion == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connexion = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connexion MySQL etablie.");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver MySQL introuvable : " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Erreur connexion MySQL : " + e.getMessage());
            }
        }
        return connexion;
    }
}