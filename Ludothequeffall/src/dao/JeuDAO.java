package dao;

import metier.Jeu;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JeuDAO implements IJeu {

    private Connection conn;

    public JeuDAO() {
        this.conn = ConnexionMySQL.getConnexion();
    }

    @Override
    public List<Jeu> getTousLesJeux() {
        List<Jeu> liste = new ArrayList<>();
        String sql = "SELECT j.id_jeu, j.nom, j.description, j.age_min, j.age_max, "
                   + "j.nb_joueurs_min, j.nb_joueurs_max, j.id_type, j.nb_exemplaires, t.libelle "
                   + "FROM jeu j JOIN type_jeu t ON j.id_type = t.id_type ORDER BY j.nom";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Jeu(
                    rs.getInt("id_jeu"), rs.getString("nom"), rs.getString("description"),
                    rs.getInt("age_min"), rs.getInt("age_max"),
                    rs.getInt("nb_joueurs_min"), rs.getInt("nb_joueurs_max"),
                    rs.getInt("id_type"), rs.getString("libelle"), rs.getInt("nb_exemplaires")
                ));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur getTousLesJeux : " + e.getMessage());
        }
        return liste;
    }

    @Override
    public List<Jeu> rechercherJeux(int age, int nbJoueurs, int idType) {
        List<Jeu> liste = new ArrayList<>();
        String sql = "SELECT j.id_jeu, j.nom, j.description, j.age_min, j.age_max, "
                   + "j.nb_joueurs_min, j.nb_joueurs_max, j.id_type, j.nb_exemplaires, t.libelle "
                   + "FROM jeu j JOIN type_jeu t ON j.id_type = t.id_type "
                   + "WHERE j.age_min <= ? AND j.age_max >= ? "
                   + "AND j.nb_joueurs_min <= ? AND j.nb_joueurs_max >= ? "
                   + (idType > 0 ? "AND j.id_type = ? " : "")
                   + "ORDER BY j.nom";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, age);
            ps.setInt(2, age);
            ps.setInt(3, nbJoueurs);
            ps.setInt(4, nbJoueurs);
            if (idType > 0) ps.setInt(5, idType);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Jeu(
                    rs.getInt("id_jeu"), rs.getString("nom"), rs.getString("description"),
                    rs.getInt("age_min"), rs.getInt("age_max"),
                    rs.getInt("nb_joueurs_min"), rs.getInt("nb_joueurs_max"),
                    rs.getInt("id_type"), rs.getString("libelle"), rs.getInt("nb_exemplaires")
                ));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur rechercherJeux : " + e.getMessage());
        }
        return liste;
    }

    @Override
    public boolean ajouterJeu(Jeu jeu) {
        String sql = "INSERT INTO jeu (nom, description, age_min, age_max, nb_joueurs_min, nb_joueurs_max, id_type, nb_exemplaires) VALUES (?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, jeu.getNom());
            ps.setString(2, jeu.getDescription());
            ps.setInt(3, jeu.getAgeMin());
            ps.setInt(4, jeu.getAgeMax());
            ps.setInt(5, jeu.getNbJoueursMin());
            ps.setInt(6, jeu.getNbJoueursMax());
            ps.setInt(7, jeu.getIdType());
            ps.setInt(8, jeu.getNbExemplaires());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur ajouterJeu : " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean modifierJeu(Jeu jeu) {
        String sql = "UPDATE jeu SET nom=?, description=?, age_min=?, age_max=?, nb_joueurs_min=?, nb_joueurs_max=?, id_type=?, nb_exemplaires=? WHERE id_jeu=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, jeu.getNom());
            ps.setString(2, jeu.getDescription());
            ps.setInt(3, jeu.getAgeMin());
            ps.setInt(4, jeu.getAgeMax());
            ps.setInt(5, jeu.getNbJoueursMin());
            ps.setInt(6, jeu.getNbJoueursMax());
            ps.setInt(7, jeu.getIdType());
            ps.setInt(8, jeu.getNbExemplaires());
            ps.setInt(9, jeu.getIdJeu());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur modifierJeu : " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean supprimerJeu(int idJeu) {
        String sql = "DELETE FROM jeu WHERE id_jeu=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idJeu);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur supprimerJeu : " + e.getMessage());
            return false;
        }
    }

    public List<String[]> getTypesJeux() {
        List<String[]> liste = new ArrayList<>();
        String sql = "SELECT id_type, libelle FROM type_jeu ORDER BY id_type";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new String[]{ rs.getString("id_type"), rs.getString("libelle") });
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur getTypesJeux : " + e.getMessage());
        }
        return liste;
    }
}