package dao;

import metier.UtilisateurApp;
import java.sql.*;

/**
 * Classe qui gere l'authentification des utilisateurs de l'application.
 * Verifie le login et le mot de passe dans la table utilisateur_app.
 */
public class AuthentificationDAO {

    private Connection conn;

    public AuthentificationDAO() {
        this.conn = ConnexionMySQL.getConnexion();
    }

    /**
     * Verifie le login et le mot de passe.
     * Retourne l'utilisateur si les informations sont correctes.
     * Retourne null si le login ou le mot de passe est incorrect.
     */
    public UtilisateurApp seConnecter(String login, String motDePasse) {
        String sql = "SELECT * FROM utilisateur_app WHERE login = ? AND mot_de_passe = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, login);
            ps.setString(2, motDePasse);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                UtilisateurApp u = new UtilisateurApp(
                    rs.getInt("id_utilisateur_app"),
                    rs.getString("login"),
                    rs.getString("mot_de_passe"),
                    rs.getString("role")
                );
                rs.close();
                ps.close();
                return u;
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur authentification : " + e.getMessage());
        }
        return null; // login ou mot de passe incorrect
    }
}