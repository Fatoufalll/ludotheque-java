package vue;

import dao.UtilisateurDAO;
import metier.Utilisateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class PanneauUtilisateurs extends JFrame {

    private JFrame            fenetreParente;
    private UtilisateurDAO    utilisateurDAO;
    private DefaultTableModel modeleTable;
    private List<Utilisateur> listeUtilisateurs;

    private JTextField champNom;
    private JTextField champPrenom;
    private JTextField champDateNaissance;
    private JTextField champTelephone;

    // Garde la reference du JTable pour clearSelection
    private JTable tableUtilisateurs;

    public PanneauUtilisateurs(JFrame parent, UtilisateurDAO utilisateurDAO) {
        this.fenetreParente  = parent;
        this.utilisateurDAO  = utilisateurDAO;

        setTitle("Gestion des utilisateurs");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { retourAccueil(); }
        });

        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(240, 248, 255));

        JLabel titre = new JLabel("Gestion des utilisateurs", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        titre.setForeground(new Color(30, 60, 120));
        panneauPrincipal.add(titre, BorderLayout.NORTH);

        // Tableau
        String[] colonnes = {"ID", "Nom", "Prenom", "Date de naissance", "Telephone"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableUtilisateurs = new JTable(modeleTable);
        tableUtilisateurs.setRowHeight(25);
        tableUtilisateurs.setFont(new Font("Arial", Font.PLAIN, 12));
        tableUtilisateurs.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tableUtilisateurs.getTableHeader().setBackground(new Color(46, 117, 182));
        tableUtilisateurs.getTableHeader().setForeground(Color.WHITE);
        tableUtilisateurs.setSelectionBackground(new Color(173, 214, 255));
        tableUtilisateurs.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableUtilisateurs.getColumnModel().getColumn(0).setMinWidth(0);
        tableUtilisateurs.getColumnModel().getColumn(0).setMaxWidth(0);
        panneauPrincipal.add(new JScrollPane(tableUtilisateurs), BorderLayout.CENTER);

        // Panneau bas
        JPanel panneauBas = new JPanel(new BorderLayout(10, 0));
        panneauBas.setBackground(new Color(240, 248, 255));

        JPanel formulaire = new JPanel(new GridLayout(4, 2, 8, 8));
        formulaire.setBorder(BorderFactory.createTitledBorder("Formulaire utilisateur"));
        formulaire.setBackground(new Color(240, 248, 255));

        formulaire.add(new JLabel("Nom :"));
        champNom = new JTextField();
        formulaire.add(champNom);

        formulaire.add(new JLabel("Prenom :"));
        champPrenom = new JTextField();
        formulaire.add(champPrenom);

        formulaire.add(new JLabel("Date naissance (AAAA-MM-JJ) :"));
        champDateNaissance = new JTextField();
        formulaire.add(champDateNaissance);

        formulaire.add(new JLabel("Telephone :"));
        champTelephone = new JTextField();
        formulaire.add(champTelephone);

        panneauBas.add(formulaire, BorderLayout.CENTER);

        JPanel panneauBoutons = new JPanel(new GridLayout(5, 1, 5, 5));
        panneauBoutons.setBackground(new Color(240, 248, 255));
        JButton btnAjouter   = creerBouton("Ajouter",   new Color(46, 160, 67));
        JButton btnModifier  = creerBouton("Modifier",  new Color(46, 117, 182));
        JButton btnSupprimer = creerBouton("Supprimer", new Color(180, 60, 60));
        JButton btnVider     = creerBouton("Vider",     new Color(150, 150, 150));
        JButton btnRetour    = creerBouton("Retour",    new Color(100, 100, 100));
        panneauBoutons.add(btnAjouter);
        panneauBoutons.add(btnModifier);
        panneauBoutons.add(btnSupprimer);
        panneauBoutons.add(btnVider);
        panneauBoutons.add(btnRetour);
        panneauBas.add(panneauBoutons, BorderLayout.EAST);

        panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);
        add(panneauPrincipal);

        chargerUtilisateurs();

        // Clic sur une ligne = remplir le formulaire
        tableUtilisateurs.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int ligne = tableUtilisateurs.getSelectedRow();
            if (ligne >= 0 && ligne < listeUtilisateurs.size()) {
                Utilisateur u = listeUtilisateurs.get(ligne);
                champNom.setText(u.getNom());
                champPrenom.setText(u.getPrenom());
                champDateNaissance.setText(u.getDateNaissance() != null ? u.getDateNaissance() : "");
                champTelephone.setText(u.getTelephone() != null ? u.getTelephone() : "");
            }
        });

        btnAjouter.addActionListener(e -> ajouter());
        btnModifier.addActionListener(e -> modifier());
        btnSupprimer.addActionListener(e -> supprimer());
        btnVider.addActionListener(e -> viderFormulaire());
        btnRetour.addActionListener(e -> retourAccueil());
    }

    private void chargerUtilisateurs() {
        modeleTable.setRowCount(0);
        listeUtilisateurs = utilisateurDAO.getTousLesUtilisateurs();
        for (Utilisateur u : listeUtilisateurs) {
            modeleTable.addRow(new Object[]{
                u.getIdUtilisateur(), u.getNom(), u.getPrenom(), u.getDateNaissance(), u.getTelephone()
            });
        }
    }

    private void ajouter() {
        if (champNom.getText().trim().isEmpty() || champPrenom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nom et prenom sont obligatoires.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Utilisateur u = new Utilisateur(champNom.getText().trim(), champPrenom.getText().trim(),
            champDateNaissance.getText().trim(), champTelephone.getText().trim());
        if (utilisateurDAO.ajouterUtilisateur(u)) {
            JOptionPane.showMessageDialog(this, "Utilisateur ajoute !");
            chargerUtilisateurs();
            viderFormulaire();
        }
    }

    private void modifier() {
        int ligne = tableUtilisateurs.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Selectionnez un utilisateur.", "Aucune selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Utilisateur u = listeUtilisateurs.get(ligne);
        u.setNom(champNom.getText().trim());
        u.setPrenom(champPrenom.getText().trim());
        u.setDateNaissance(champDateNaissance.getText().trim());
        u.setTelephone(champTelephone.getText().trim());
        if (utilisateurDAO.modifierUtilisateur(u)) {
            JOptionPane.showMessageDialog(this, "Utilisateur modifie !");
            chargerUtilisateurs();
            viderFormulaire();
        }
    }

    private void supprimer() {
        int ligne = tableUtilisateurs.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Selectionnez un utilisateur.", "Aucune selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Utilisateur u = listeUtilisateurs.get(ligne);
        int rep = JOptionPane.showConfirmDialog(this,
            "Supprimer " + u.getPrenom() + " " + u.getNom() + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (rep == JOptionPane.YES_OPTION && utilisateurDAO.supprimerUtilisateur(u.getIdUtilisateur())) {
            JOptionPane.showMessageDialog(this, "Utilisateur supprime !");
            chargerUtilisateurs();
            viderFormulaire();
        }
    }

    private void viderFormulaire() {
        champNom.setText("");
        champPrenom.setText("");
        champDateNaissance.setText("");
        champTelephone.setText("");
        tableUtilisateurs.clearSelection();
    }

    private void retourAccueil() {
        fenetreParente.setVisible(true);
        dispose();
    }

    private JButton creerBouton(String texte, Color couleur) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBackground(couleur);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}