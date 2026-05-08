package dao;

import metier.Emprunt;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpruntDAO implements IEmprunt {

    private Connection conn;

    public EmpruntDAO() {
        this.conn = ConnexionMySQL.getConnexion();
    }

    @Override
    public List<Emprunt> getEmpruntsEnCours() {
        List<Emprunt> liste = new ArrayList<>();
        String sql = "SELECT e.id_emprunt, e.id_utilisateur, e.id_jeu, "
                   + "e.date_emprunt, e.date_retour_prevue, e.date_retour_effective, "
                   + "u.nom, u.prenom, j.nom AS nom_jeu "
                   + "FROM emprunt e "
                   + "JOIN utilisateur u ON e.id_utilisateur = u.id_utilisateur "
                   + "JOIN jeu j ON e.id_jeu = j.id_jeu "
                   + "WHERE e.date_retour_effective IS NULL "
                   + "ORDER BY e.date_retour_prevue";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Emprunt(
                    rs.getInt("id_emprunt"), rs.getInt("id_utilisateur"), rs.getInt("id_jeu"),
                    rs.getString("date_emprunt"), rs.getString("date_retour_prevue"),
                    rs.getString("date_retour_effective"),
                    rs.getString("nom"), rs.getString("prenom"), rs.getString("nom_jeu")
                ));
            }
            rs.close(); ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur getEmpruntsEnCours : " + e.getMessage());
        }
        return liste;
    }

    @Override
    public boolean ajouterEmprunt(Emprunt emprunt) {
        String sql = "INSERT INTO emprunt (id_utilisateur, id_jeu, date_emprunt, date_retour_prevue) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, emprunt.getIdUtilisateur());
            ps.setInt(2, emprunt.getIdJeu());
            ps.setString(3, emprunt.getDateEmprunt());
            ps.setString(4, emprunt.getDateRetourPrevue());
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur ajouterEmprunt : " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean enregistrerRetour(int idEmprunt, String dateRetourEffective) {
        String sql = "UPDATE emprunt SET date_retour_effective=? WHERE id_emprunt=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dateRetourEffective);
            ps.setInt(2, idEmprunt);
            ps.executeUpdate();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Erreur enregistrerRetour : " + e.getMessage());
            return false;
        }
    }

    public boolean jeuEstEmprunte(int idJeu) {
        String sql = "SELECT COUNT(*) FROM emprunt WHERE id_jeu=? AND date_retour_effective IS NULL";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idJeu);
            ResultSet rs = ps.executeQuery();
            boolean emprunte = rs.next() && rs.getInt(1) > 0;
            rs.close(); ps.close();
            return emprunte;
        } catch (SQLException e) {
            System.out.println("Erreur jeuEstEmprunte : " + e.getMessage());
            return false;
        }
    }
}