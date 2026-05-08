package vue;

import dao.JeuDAO;
import metier.Jeu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

public class PanneauRecherche extends JFrame {

    private JFrame            fenetreParente;
    private JeuDAO            jeuDAO;
    private JComboBox<String> comboAge;
    private JComboBox<String> comboType;
    private JTextField        champNbJoueurs;
    private DefaultTableModel modeleTable;

    public PanneauRecherche(JFrame parent, JeuDAO jeuDAO) {
        this.fenetreParente = parent;
        this.jeuDAO         = jeuDAO;

        setTitle("Rechercher un jeu");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { retourAccueil(); }
        });

        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(240, 248, 255));

        // ── Titre ──
        JLabel titre = new JLabel("Rechercher un jeu adapte", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        titre.setForeground(new Color(30, 60, 120));

        // ── Filtres ──
        JPanel panneauFiltres = new JPanel(new GridLayout(4, 2, 10, 10));
        panneauFiltres.setBackground(new Color(240, 248, 255));
        panneauFiltres.setBorder(BorderFactory.createTitledBorder("Criteres de recherche"));

        panneauFiltres.add(new JLabel("Age de l'enfant :"));
        comboAge = new JComboBox<>(new String[]{"4","5","6","7","8","9","10","11","12","13","14","15","16","17","18"});
        panneauFiltres.add(comboAge);

        panneauFiltres.add(new JLabel("Nombre de joueurs :"));
        champNbJoueurs = new JTextField("2");
        panneauFiltres.add(champNbJoueurs);

        panneauFiltres.add(new JLabel("Type de jeu :"));
        comboType = new JComboBox<>();
        comboType.addItem("0 - Tous les types");
        for (String[] t : jeuDAO.getTypesJeux()) {
            comboType.addItem(t[0] + " - " + t[1]);
        }
        panneauFiltres.add(comboType);

        JButton btnRechercher = creerBouton("Rechercher", new Color(46, 117, 182));
        JButton btnRetour     = creerBouton("Retour",     new Color(100, 100, 100));
        panneauFiltres.add(btnRechercher);
        panneauFiltres.add(btnRetour);

        // ── Panneau haut ──
        JPanel panneauHaut = new JPanel(new BorderLayout(5, 8));
        panneauHaut.setBackground(new Color(240, 248, 255));
        panneauHaut.add(titre, BorderLayout.NORTH);
        panneauHaut.add(panneauFiltres, BorderLayout.CENTER);
        panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);

        // ── Tableau ──
        String[] colonnes = {"Nom du jeu", "Age", "Type", "Joueurs", "Exemplaires"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(modeleTable);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(46, 117, 182));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(173, 214, 255));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultats"));
        panneauPrincipal.add(scroll, BorderLayout.CENTER);

        add(panneauPrincipal);

        btnRechercher.addActionListener(e -> rechercherJeux());
        btnRetour.addActionListener(e -> retourAccueil());
    }

    private void rechercherJeux() {
        int age = Integer.parseInt((String) comboAge.getSelectedItem());
        int nbJoueurs;
        try {
            nbJoueurs = Integer.parseInt(champNbJoueurs.getText().trim());
            if (nbJoueurs < 1) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Saisissez un nombre de joueurs valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int idType = Integer.parseInt(((String) comboType.getSelectedItem()).split(" - ")[0]);

        List<Jeu> resultats = jeuDAO.rechercherJeux(age, nbJoueurs, idType);
        modeleTable.setRowCount(0);

        if (resultats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun jeu ne correspond a ces criteres.", "Aucun resultat", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        for (Jeu j : resultats) {
            modeleTable.addRow(new Object[]{
                j.getNom(),
                j.getAgeMin() + "-" + j.getAgeMax() + " ans",
                j.getTypeLibelle(),
                j.getNbJoueursMin() + " a " + j.getNbJoueursMax(),
                j.getNbExemplaires()
            });
        }
    }

    private void retourAccueil() {
        fenetreParente.setVisible(true);
        dispose();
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