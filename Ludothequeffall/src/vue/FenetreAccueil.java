package vue;

import dao.EmpruntDAO;
import dao.JeuDAO;
import dao.UtilisateurDAO;
import metier.UtilisateurApp;

import javax.swing.*;
import java.awt.*;

public class FenetreAccueil extends JFrame {

    private JeuDAO         jeuDAO;
    private UtilisateurDAO utilisateurDAO;
    private EmpruntDAO     empruntDAO;
    private UtilisateurApp utilisateurConnecte;

    public FenetreAccueil(JeuDAO jeuDAO, UtilisateurDAO utilisateurDAO,
                          EmpruntDAO empruntDAO, UtilisateurApp utilisateur) {
        this.jeuDAO              = jeuDAO;
        this.utilisateurDAO      = utilisateurDAO;
        this.empruntDAO          = empruntDAO;
        this.utilisateurConnecte = utilisateur;

        setTitle("Ludotheque - Accueil");
        setSize(500, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panneauPrincipal = new JPanel(new BorderLayout());
        panneauPrincipal.setBackground(new Color(240, 248, 255));

        // Titre
        JLabel titre = new JLabel("Bienvenue a la Ludotheque", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 22));
        titre.setForeground(new Color(30, 60, 120));
        titre.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 10));

        // Info utilisateur connecte
        JLabel labelUtilisateur = new JLabel(
            "Connecte : " + utilisateur.getLogin() + "  |  Role : " + utilisateur.getRole(),
            SwingConstants.CENTER
        );
        labelUtilisateur.setFont(new Font("Arial", Font.ITALIC, 11));
        labelUtilisateur.setForeground(new Color(46, 117, 182));

        JPanel panneauTitre = new JPanel(new BorderLayout(4, 4));
        panneauTitre.setBackground(new Color(240, 248, 255));
        panneauTitre.add(titre, BorderLayout.NORTH);
        panneauTitre.add(labelUtilisateur, BorderLayout.CENTER);
        panneauPrincipal.add(panneauTitre, BorderLayout.NORTH);

        JLabel sousTitre = new JLabel("Que souhaitez-vous faire ?", SwingConstants.CENTER);
        sousTitre.setFont(new Font("Arial", Font.ITALIC, 13));
        sousTitre.setForeground(Color.GRAY);

        // Boutons
        JPanel panneauBoutons = new JPanel(new GridLayout(6, 1, 10, 10));
        panneauBoutons.setBorder(BorderFactory.createEmptyBorder(15, 80, 20, 80));
        panneauBoutons.setBackground(new Color(240, 248, 255));

        JButton btnRecherche    = creerBouton("Rechercher un jeu",         new Color(46, 117, 182));
        JButton btnJeux         = creerBouton("Gerer le catalogue de jeux", new Color(46, 117, 182));
        JButton btnUtilisateurs = creerBouton("Gerer les utilisateurs",    new Color(46, 117, 182));
        JButton btnEmprunts     = creerBouton("Gerer les emprunts",        new Color(46, 117, 182));
        JButton btnDeconnexion  = creerBouton("Se deconnecter",            new Color(180, 120, 0));
        JButton btnQuitter      = creerBouton("Quitter",                   new Color(180, 60, 60));

        // Desactiver les boutons selon le role
        if (utilisateur.estAnimateur()) {
            btnJeux.setEnabled(false);
            btnJeux.setBackground(new Color(180, 180, 180));
            btnJeux.setToolTipText("Acces reserve au gestionnaire");
            btnUtilisateurs.setEnabled(false);
            btnUtilisateurs.setBackground(new Color(180, 180, 180));
            btnUtilisateurs.setToolTipText("Acces reserve au gestionnaire");
        }

        panneauBoutons.add(btnRecherche);
        panneauBoutons.add(btnJeux);
        panneauBoutons.add(btnUtilisateurs);
        panneauBoutons.add(btnEmprunts);
        panneauBoutons.add(btnDeconnexion);
        panneauBoutons.add(btnQuitter);

        JPanel panneauCentre = new JPanel(new BorderLayout());
        panneauCentre.setBackground(new Color(240, 248, 255));
        panneauCentre.add(sousTitre, BorderLayout.NORTH);
        panneauCentre.add(panneauBoutons, BorderLayout.CENTER);
        panneauPrincipal.add(panneauCentre, BorderLayout.CENTER);

        add(panneauPrincipal);

        // Actions
        btnRecherche.addActionListener(e -> {
            setVisible(false);
            new PanneauRecherche(this, jeuDAO).setVisible(true);
        });
        btnJeux.addActionListener(e -> {
            setVisible(false);
            new PanneauJeux(this, jeuDAO, empruntDAO).setVisible(true);
        });
        btnUtilisateurs.addActionListener(e -> {
            setVisible(false);
            new PanneauUtilisateurs(this, utilisateurDAO).setVisible(true);
        });
        btnEmprunts.addActionListener(e -> {
            setVisible(false);
            new PanneauEmprunts(this, empruntDAO, jeuDAO, utilisateurDAO).setVisible(true);
        });
        btnDeconnexion.addActionListener(e -> {
            int rep = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vous deconnecter ?", "Deconnexion", JOptionPane.YES_NO_OPTION);
            if (rep == JOptionPane.YES_OPTION) {
                dispose();
                new FenetreConnexion(jeuDAO, utilisateurDAO, empruntDAO).setVisible(true);
            }
        });
        btnQuitter.addActionListener(e -> {
            int rep = JOptionPane.showConfirmDialog(this,
                "Voulez-vous vraiment quitter ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (rep == JOptionPane.YES_OPTION) System.exit(0);
        });
    }

    private JButton creerBouton(String texte, Color couleur) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(couleur);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}