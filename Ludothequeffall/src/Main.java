import dao.ConnexionMySQL;
import dao.EmpruntDAO;
import dao.JeuDAO;
import dao.UtilisateurDAO;
import vue.FenetreConnexion;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        // Initialiser la connexion une seule fois
        ConnexionMySQL.getConnexion();

        // Creer une seule instance de chaque DAO
        JeuDAO         jeuDAO         = new JeuDAO();
        UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
        EmpruntDAO     empruntDAO     = new EmpruntDAO();

        // Lancer la fenetre de CONNEXION (plus l'accueil directement)
        SwingUtilities.invokeLater(() -> {
            new FenetreConnexion(jeuDAO, utilisateurDAO, empruntDAO).setVisible(true);
        });
    }
}