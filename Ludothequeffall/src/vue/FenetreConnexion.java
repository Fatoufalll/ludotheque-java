package vue;

import dao.AuthentificationDAO;
import dao.EmpruntDAO;
import dao.JeuDAO;
import dao.UtilisateurDAO;
import metier.UtilisateurApp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Fenetre de connexion.
 * Premier ecran affiche au lancement de l'application.
 * Verifie le login et le mot de passe avant d'ouvrir l'accueil.
 * Gestion des droits :
 *   - gestionnaire : acces complet a toutes les fonctionnalites
 *   - animateur    : acces limite a la recherche et aux emprunts
 */
public class FenetreConnexion extends JFrame {

    private JTextField     champLogin;
    private JPasswordField champMotDePasse;
    private JButton        btnConnecter;
    private JLabel         labelErreur;

    private AuthentificationDAO authDAO;
    private JeuDAO              jeuDAO;
    private UtilisateurDAO      utilisateurDAO;
    private EmpruntDAO          empruntDAO;

    public FenetreConnexion(JeuDAO jeuDAO, UtilisateurDAO utilisateurDAO, EmpruntDAO empruntDAO) {
        this.authDAO        = new AuthentificationDAO();
        this.jeuDAO         = jeuDAO;
        this.utilisateurDAO = utilisateurDAO;
        this.empruntDAO     = empruntDAO;

        setTitle("Ludotheque - Connexion");
        setSize(380, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBackground(new Color(240, 248, 255));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Titre
        JLabel titre = new JLabel("Ludotheque", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 24));
        titre.setForeground(new Color(30, 60, 120));

        JLabel sousTitre = new JLabel("Veuillez vous connecter", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Arial", Font.ITALIC, 13));
        sousTitre.setForeground(Color.GRAY);

        JPanel panneauTitre = new JPanel(new BorderLayout(4, 4));
        panneauTitre.setBackground(new Color(240, 248, 255));
        panneauTitre.add(titre, BorderLayout.NORTH);
        panneauTitre.add(sousTitre, BorderLayout.CENTER);
        panneauPrincipal.add(panneauTitre, BorderLayout.NORTH);

        // Formulaire
        JPanel formulaire = new JPanel(new GridLayout(5, 1, 8, 8));
        formulaire.setBackground(new Color(240, 248, 255));

        JLabel labelLogin = new JLabel("Identifiant :");
        labelLogin.setFont(new Font("Arial", Font.BOLD, 13));
        formulaire.add(labelLogin);

        champLogin = new JTextField();
        champLogin.setFont(new Font("Arial", Font.PLAIN, 13));
        champLogin.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(46, 117, 182)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        formulaire.add(champLogin);

        JLabel labelMdp = new JLabel("Mot de passe :");
        labelMdp.setFont(new Font("Arial", Font.BOLD, 13));
        formulaire.add(labelMdp);

        champMotDePasse = new JPasswordField();
        champMotDePasse.setFont(new Font("Arial", Font.PLAIN, 13));
        champMotDePasse.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(46, 117, 182)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        formulaire.add(champMotDePasse);

        // Message erreur (invisible au debut)
        labelErreur = new JLabel("Identifiant ou mot de passe incorrect.", SwingConstants.CENTER);
        labelErreur.setFont(new Font("Arial", Font.ITALIC, 11));
        labelErreur.setForeground(Color.RED);
        labelErreur.setVisible(false);
        formulaire.add(labelErreur);

        panneauPrincipal.add(formulaire, BorderLayout.CENTER);

        // Bouton connexion
        btnConnecter = new JButton("Se connecter");
        btnConnecter.setFont(new Font("Arial", Font.BOLD, 14));
        btnConnecter.setBackground(new Color(46, 117, 182));
        btnConnecter.setForeground(Color.WHITE);
        btnConnecter.setFocusPainted(false);
        btnConnecter.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnConnecter.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panneauPrincipal.add(btnConnecter, BorderLayout.SOUTH);

        add(panneauPrincipal);

        // Actions
        btnConnecter.addActionListener(e -> seConnecter());

        // Appuyer sur Entree = connexion
        champMotDePasse.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) seConnecter();
            }
        });

        champLogin.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) champMotDePasse.requestFocus();
            }
        });
    }

    private void seConnecter() {
        String login      = champLogin.getText().trim();
        String motDePasse = new String(champMotDePasse.getPassword()).trim();

        if (login.isEmpty() || motDePasse.isEmpty()) {
            labelErreur.setText("Veuillez remplir tous les champs.");
            labelErreur.setVisible(true);
            return;
        }

        UtilisateurApp utilisateur = authDAO.seConnecter(login, motDePasse);

        if (utilisateur == null) {
            // Identifiants incorrects
            labelErreur.setText("Identifiant ou mot de passe incorrect.");
            labelErreur.setVisible(true);
            champMotDePasse.setText("");
            return;
        }

        // Connexion reussie -> ouvrir l'accueil avec les droits
        System.out.println("Connexion reussie : " + utilisateur);
        dispose();
        new FenetreAccueil(jeuDAO, utilisateurDAO, empruntDAO, utilisateur).setVisible(true);
    }
}