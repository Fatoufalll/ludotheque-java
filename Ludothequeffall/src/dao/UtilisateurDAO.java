package dao;

import metier.Utilisateur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO implements IUtilisateur {

    private Connection conn;

    public UtilisateurDAO() {
        this.conn = ConnexionMySQL.getConnexion();
    }

    @Override
    public List<Utilisateur> getTousLesUtilisateurs() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT id_utilisateur, nom, prenom, date_naissance, telephone FROM utilisateur ORDER BY nom, prenom";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Utilisateur(
                    rs.getInt("id_utilisateur"), rs.getString("nom"), rs.getString("prenom"),
                    rs.getString("date_naissance"), rs.getString("telephone")
                ));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur getTousLesUtilisateurs : " + e.getMessage());
        }
        return liste;
    }

    @Override
    public boolean ajouterUtilisateur(Utilisateur u) {
        String sql = "INSERT INTO utilisateur (nom, prenom, date_naissance, telephone) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getDateNaissance());
            ps.setString(4, u.getTelephone());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur ajouterUtilisateur : " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean modifierUtilisateur(Utilisateur u) {
        String sql = "UPDATE utilisateur SET nom=?, prenom=?, date_naissance=?, telephone=? WHERE id_utilisateur=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u.getNom());
            ps.setString(2, u.getPrenom());
            ps.setString(3, u.getDateNaissance());
            ps.setString(4, u.getTelephone());
            ps.setInt(5, u.getIdUtilisateur());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur modifierUtilisateur : " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean supprimerUtilisateur(int idUtilisateur) {
        String sql = "DELETE FROM utilisateur WHERE id_utilisateur=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idUtilisateur);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur supprimerUtilisateur : " + e.getMessage());
            return false;
        }
    }
}