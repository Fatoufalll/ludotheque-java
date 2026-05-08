package vue;

import dao.EmpruntDAO;
import dao.JeuDAO;
import metier.Jeu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class PanneauJeux extends JFrame {

    private JFrame            fenetreParente;
    private JeuDAO            jeuDAO;
    private EmpruntDAO        empruntDAO;
    private DefaultTableModel modeleTable;
    private List<Jeu>         listeJeux;

    public PanneauJeux(JFrame parent, JeuDAO jeuDAO, EmpruntDAO empruntDAO) {
        this.fenetreParente = parent;
        this.jeuDAO         = jeuDAO;
        this.empruntDAO     = empruntDAO;

        setTitle("Gestion du catalogue de jeux");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { retourAccueil(); }
        });

        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(240, 248, 255));

        JLabel titre = new JLabel("Catalogue des jeux", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        titre.setForeground(new Color(30, 60, 120));
        panneauPrincipal.add(titre, BorderLayout.NORTH);

        // Tableau
        String[] colonnes = {"ID", "Nom", "Age min", "Age max", "Type", "Joueurs min", "Joueurs max", "Exemplaires"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tableJeux = new JTable(modeleTable);
        tableJeux.setRowHeight(25);
        tableJeux.setFont(new Font("Arial", Font.PLAIN, 12));
        tableJeux.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tableJeux.getTableHeader().setBackground(new Color(46, 117, 182));
        tableJeux.getTableHeader().setForeground(Color.WHITE);
        tableJeux.setSelectionBackground(new Color(173, 214, 255));
        tableJeux.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Cacher colonne ID
        tableJeux.getColumnModel().getColumn(0).setMinWidth(0);
        tableJeux.getColumnModel().getColumn(0).setMaxWidth(0);
        panneauPrincipal.add(new JScrollPane(tableJeux), BorderLayout.CENTER);

        // Boutons
        JPanel panneauBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panneauBoutons.setBackground(new Color(240, 248, 255));
        JButton btnAjouter    = creerBouton("Ajouter",    new Color(46, 160, 67));
        JButton btnModifier   = creerBouton("Modifier",   new Color(46, 117, 182));
        JButton btnSupprimer  = creerBouton("Supprimer",  new Color(180, 60, 60));
        JButton btnActualiser = creerBouton("Actualiser", new Color(100, 100, 100));
        JButton btnRetour     = creerBouton("Retour",     new Color(100, 100, 100));
        panneauBoutons.add(btnAjouter);
        panneauBoutons.add(btnModifier);
        panneauBoutons.add(btnSupprimer);
        panneauBoutons.add(btnActualiser);
        panneauBoutons.add(btnRetour);
        panneauPrincipal.add(panneauBoutons, BorderLayout.SOUTH);

        add(panneauPrincipal);
        chargerJeux();

        btnAjouter.addActionListener(e ->
            new FormulaireJeu(this, jeuDAO, null).setVisible(true));
        btnModifier.addActionListener(e -> {
            int ligne = tableJeux.getSelectedRow();
            if (ligne == -1) { JOptionPane.showMessageDialog(this, "Selectionnez un jeu.", "Aucune selection", JOptionPane.WARNING_MESSAGE); return; }
            new FormulaireJeu(this, jeuDAO, listeJeux.get(ligne)).setVisible(true);
        });
        btnSupprimer.addActionListener(e -> {
            int ligne = tableJeux.getSelectedRow();
            if (ligne == -1) { JOptionPane.showMessageDialog(this, "Selectionnez un jeu.", "Aucune selection", JOptionPane.WARNING_MESSAGE); return; }
            Jeu jeu = listeJeux.get(ligne);
            if (empruntDAO.jeuEstEmprunte(jeu.getIdJeu())) {
                JOptionPane.showMessageDialog(this, "Impossible : ce jeu est actuellement emprunte.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int rep = JOptionPane.showConfirmDialog(this, "Supprimer \"" + jeu.getNom() + "\" ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (rep == JOptionPane.YES_OPTION && jeuDAO.supprimerJeu(jeu.getIdJeu())) {
                JOptionPane.showMessageDialog(this, "Jeu supprime.");
                chargerJeux();
            }
        });
        btnActualiser.addActionListener(e -> chargerJeux());
        btnRetour.addActionListener(e -> retourAccueil());
    }

    public void chargerJeux() {
        modeleTable.setRowCount(0);
        listeJeux = jeuDAO.getTousLesJeux();
        for (Jeu j : listeJeux) {
            modeleTable.addRow(new Object[]{
                j.getIdJeu(), j.getNom(), j.getAgeMin(), j.getAgeMax(),
                j.getTypeLibelle(), j.getNbJoueursMin(), j.getNbJoueursMax(), j.getNbExemplaires()
            });
        }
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