package vue;

import dao.EmpruntDAO;
import dao.JeuDAO;
import dao.UtilisateurDAO;
import metier.Emprunt;
import metier.Jeu;
import metier.Utilisateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.util.List;

public class PanneauEmprunts extends JFrame {

    private JFrame            fenetreParente;
    private EmpruntDAO        empruntDAO;
    private JeuDAO            jeuDAO;
    private UtilisateurDAO    utilisateurDAO;

    private DefaultTableModel modeleTable;
    private List<Emprunt>     listeEmprunts;
    private List<Utilisateur> listeUtilisateurs;
    private List<Jeu>         listeJeux;

    private JTable            tableEmprunts;
    private JComboBox<String> comboUtilisateur;
    private JComboBox<String> comboJeu;
    private JTextField        champDateRetour;

    public PanneauEmprunts(JFrame parent, EmpruntDAO empruntDAO, JeuDAO jeuDAO, UtilisateurDAO utilisateurDAO) {
        this.fenetreParente = parent;
        this.empruntDAO     = empruntDAO;
        this.jeuDAO         = jeuDAO;
        this.utilisateurDAO = utilisateurDAO;

        setTitle("Gestion des emprunts");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { retourAccueil(); }
        });

        JPanel panneauPrincipal = new JPanel(new BorderLayout(10, 10));
        panneauPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panneauPrincipal.setBackground(new Color(240, 248, 255));

        // ── Titre ──
        JLabel titre = new JLabel("Gestion des emprunts", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        titre.setForeground(new Color(30, 60, 120));
        panneauPrincipal.add(titre, BorderLayout.NORTH);

        // ── Tableau avec lignes rouges pour les retards ──
        String[] colonnes = {"ID", "Utilisateur", "Jeu emprunte", "Date emprunt", "Retour prevu", "Statut"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tableEmprunts = new JTable(modeleTable) {
            @Override
            public Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int col) {
                Component comp = super.prepareRenderer(renderer, row, col);
                String statut = (String) modeleTable.getValueAt(row, 5);
                if ("EN RETARD".equals(statut)) {
                    comp.setForeground(Color.RED);
                    comp.setFont(comp.getFont().deriveFont(Font.BOLD));
                } else {
                    comp.setForeground(Color.BLACK);
                    comp.setFont(comp.getFont().deriveFont(Font.PLAIN));
                }
                return comp;
            }
        };
        tableEmprunts.setRowHeight(25);
        tableEmprunts.setFont(new Font("Arial", Font.PLAIN, 12));
        tableEmprunts.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tableEmprunts.getTableHeader().setBackground(new Color(46, 117, 182));
        tableEmprunts.getTableHeader().setForeground(Color.WHITE);
        tableEmprunts.setSelectionBackground(new Color(173, 214, 255));
        tableEmprunts.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Cacher colonne ID
        tableEmprunts.getColumnModel().getColumn(0).setMinWidth(0);
        tableEmprunts.getColumnModel().getColumn(0).setMaxWidth(0);

        JScrollPane scroll = new JScrollPane(tableEmprunts);
        panneauPrincipal.add(scroll, BorderLayout.CENTER);

        // ── Panneau bas : formulaire + boutons ──
        JPanel panneauBas = new JPanel(new BorderLayout(10, 0));
        panneauBas.setBackground(new Color(240, 248, 255));

        JPanel formulaire = new JPanel(new GridLayout(3, 2, 8, 8));
        formulaire.setBorder(BorderFactory.createTitledBorder("Nouvel emprunt"));
        formulaire.setBackground(new Color(240, 248, 255));

        formulaire.add(new JLabel("Utilisateur :"));
        comboUtilisateur = new JComboBox<>();
        formulaire.add(comboUtilisateur);

        formulaire.add(new JLabel("Jeu :"));
        comboJeu = new JComboBox<>();
        formulaire.add(comboJeu);

        formulaire.add(new JLabel("Date retour prevue (AAAA-MM-JJ) :"));
        champDateRetour = new JTextField();
        formulaire.add(champDateRetour);

        panneauBas.add(formulaire, BorderLayout.CENTER);

        JPanel panneauBoutons = new JPanel(new GridLayout(4, 1, 5, 5));
        panneauBoutons.setBackground(new Color(240, 248, 255));
        JButton btnEnregistrer = creerBouton("Enregistrer emprunt", new Color(46, 160, 67));
        JButton btnRetourJeu   = creerBouton("Retour du jeu",       new Color(46, 117, 182));
        JButton btnActualiser  = creerBouton("Actualiser",          new Color(150, 150, 150));
        JButton btnRetour      = creerBouton("Retour accueil",      new Color(100, 100, 100));
        panneauBoutons.add(btnEnregistrer);
        panneauBoutons.add(btnRetourJeu);
        panneauBoutons.add(btnActualiser);
        panneauBoutons.add(btnRetour);
        panneauBas.add(panneauBoutons, BorderLayout.EAST);

        panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);
        add(panneauPrincipal);

        // Charger les donnees au demarrage
        chargerEmprunts();
        chargerComboBoxes();

        btnEnregistrer.addActionListener(e -> enregistrerEmprunt());
        btnRetourJeu.addActionListener(e -> enregistrerRetour());
        btnActualiser.addActionListener(e -> { chargerEmprunts(); chargerComboBoxes(); });
        btnRetour.addActionListener(e -> retourAccueil());
    }

    private void chargerEmprunts() {
        modeleTable.setRowCount(0);
        listeEmprunts = empruntDAO.getEmpruntsEnCours();
        for (Emprunt em : listeEmprunts) {
            modeleTable.addRow(new Object[]{
                em.getIdEmprunt(),
                em.getPrenomUtilisateur() + " " + em.getNomUtilisateur(),
                em.getNomJeu(),
                em.getDateEmprunt(),
                em.getDateRetourPrevue(),
                em.estEnRetard() ? "EN RETARD" : "En cours"
            });
        }
    }

    private void chargerComboBoxes() {
        comboUtilisateur.removeAllItems();
        listeUtilisateurs = utilisateurDAO.getTousLesUtilisateurs();
        for (Utilisateur u : listeUtilisateurs) {
            comboUtilisateur.addItem(u.getIdUtilisateur() + " - " + u.getPrenom() + " " + u.getNom());
        }

        comboJeu.removeAllItems();
        listeJeux = jeuDAO.getTousLesJeux();
        for (Jeu j : listeJeux) {
            comboJeu.addItem(j.getIdJeu() + " - " + j.getNom());
        }
    }

    private void enregistrerEmprunt() {
        if (comboUtilisateur.getSelectedItem() == null || comboJeu.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selectionnez un utilisateur et un jeu.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (champDateRetour.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Saisissez une date de retour prevue (AAAA-MM-JJ).", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int idUtilisateur = Integer.parseInt(comboUtilisateur.getSelectedItem().toString().split(" - ")[0]);
        int idJeu         = Integer.parseInt(comboJeu.getSelectedItem().toString().split(" - ")[0]);
        String aujourd_hui = LocalDate.now().toString();
        String dateRetour  = champDateRetour.getText().trim();

        Emprunt emprunt = new Emprunt(idUtilisateur, idJeu, aujourd_hui, dateRetour);
        if (empruntDAO.ajouterEmprunt(emprunt)) {
            JOptionPane.showMessageDialog(this, "Emprunt enregistre !");
            champDateRetour.setText("");
            chargerEmprunts();
            chargerComboBoxes();
        } else {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'enregistrement.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void enregistrerRetour() {
        int ligne = tableEmprunts.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Selectionnez un emprunt dans le tableau.", "Aucune selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Emprunt em = listeEmprunts.get(ligne);
        int rep = JOptionPane.showConfirmDialog(this,
            "Confirmer le retour du jeu :\n\"" + em.getNomJeu() + "\"\nde "
            + em.getPrenomUtilisateur() + " " + em.getNomUtilisateur() + " ?",
            "Confirmation retour", JOptionPane.YES_NO_OPTION);
        if (rep == JOptionPane.YES_OPTION) {
            if (empruntDAO.enregistrerRetour(em.getIdEmprunt(), LocalDate.now().toString())) {
                JOptionPane.showMessageDialog(this, "Retour enregistre !");
                chargerEmprunts();
                chargerComboBoxes();
            }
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