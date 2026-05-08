package vue;

import dao.JeuDAO;
import metier.Jeu;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FormulaireJeu extends JDialog {

    private JeuDAO      jeuDAO;
    private PanneauJeux panneauParent;
    private Jeu         jeuAModifier;

    private JTextField        champNom;
    private JTextField        champDescription;
    private JTextField        champAgeMin;
    private JTextField        champAgeMax;
    private JTextField        champJoueursMin;
    private JTextField        champJoueursMax;
    private JTextField        champExemplaires;
    private JComboBox<String> comboType;

    public FormulaireJeu(PanneauJeux parent, JeuDAO jeuDAO, Jeu jeu) {
        super(parent, jeu == null ? "Ajouter un jeu" : "Modifier un jeu", true);
        this.panneauParent = parent;
        this.jeuDAO        = jeuDAO;
        this.jeuAModifier  = jeu;

        setSize(400, 380);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel panneau = new JPanel(new GridLayout(9, 2, 8, 8));
        panneau.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panneau.add(new JLabel("Nom :"));
        champNom = new JTextField();
        panneau.add(champNom);

        panneau.add(new JLabel("Description :"));
        champDescription = new JTextField();
        panneau.add(champDescription);

        panneau.add(new JLabel("Age minimum :"));
        champAgeMin = new JTextField();
        panneau.add(champAgeMin);

        panneau.add(new JLabel("Age maximum :"));
        champAgeMax = new JTextField();
        panneau.add(champAgeMax);

        panneau.add(new JLabel("Joueurs minimum :"));
        champJoueursMin = new JTextField();
        panneau.add(champJoueursMin);

        panneau.add(new JLabel("Joueurs maximum :"));
        champJoueursMax = new JTextField();
        panneau.add(champJoueursMax);

        panneau.add(new JLabel("Nb exemplaires :"));
        champExemplaires = new JTextField();
        panneau.add(champExemplaires);

        panneau.add(new JLabel("Type de jeu :"));
        comboType = new JComboBox<>();
        List<String[]> types = jeuDAO.getTypesJeux();
        for (String[] t : types) comboType.addItem(t[0] + " - " + t[1]);
        panneau.add(comboType);

        JButton btnValider = creerBouton("Valider",  new Color(46, 160, 67));
        JButton btnAnnuler = creerBouton("Annuler",  new Color(180, 60, 60));
        panneau.add(btnValider);
        panneau.add(btnAnnuler);

        add(panneau);

        if (jeuAModifier != null) {
            champNom.setText(jeuAModifier.getNom());
            champDescription.setText(jeuAModifier.getDescription());
            champAgeMin.setText(String.valueOf(jeuAModifier.getAgeMin()));
            champAgeMax.setText(String.valueOf(jeuAModifier.getAgeMax()));
            champJoueursMin.setText(String.valueOf(jeuAModifier.getNbJoueursMin()));
            champJoueursMax.setText(String.valueOf(jeuAModifier.getNbJoueursMax()));
            champExemplaires.setText(String.valueOf(jeuAModifier.getNbExemplaires()));
            for (int i = 0; i < comboType.getItemCount(); i++) {
                if (comboType.getItemAt(i).startsWith(jeuAModifier.getIdType() + " ")) {
                    comboType.setSelectedIndex(i); break;
                }
            }
        }

        btnValider.addActionListener(e -> valider());
        btnAnnuler.addActionListener(e -> dispose());
    }

    private void valider() {
        if (champNom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int ageMin      = Integer.parseInt(champAgeMin.getText().trim());
            int ageMax      = Integer.parseInt(champAgeMax.getText().trim());
            int joueursMin  = Integer.parseInt(champJoueursMin.getText().trim());
            int joueursMax  = Integer.parseInt(champJoueursMax.getText().trim());
            int exemplaires = Integer.parseInt(champExemplaires.getText().trim());
            int idType      = Integer.parseInt(((String) comboType.getSelectedItem()).split(" - ")[0]);

            if (jeuAModifier == null) {
                Jeu nouveau = new Jeu(champNom.getText().trim(), champDescription.getText().trim(),
                    ageMin, ageMax, joueursMin, joueursMax, idType, exemplaires);
                if (jeuDAO.ajouterJeu(nouveau)) {
                    JOptionPane.showMessageDialog(this, "Jeu ajoute avec succes !");
                    panneauParent.chargerJeux();
                    dispose();
                }
            } else {
                jeuAModifier.setNom(champNom.getText().trim());
                jeuAModifier.setDescription(champDescription.getText().trim());
                jeuAModifier.setAgeMin(ageMin);
                jeuAModifier.setAgeMax(ageMax);
                jeuAModifier.setNbJoueursMin(joueursMin);
                jeuAModifier.setNbJoueursMax(joueursMax);
                jeuAModifier.setIdType(idType);
                jeuAModifier.setNbExemplaires(exemplaires);
                if (jeuDAO.modifierJeu(jeuAModifier)) {
                    JOptionPane.showMessageDialog(this, "Jeu modifie avec succes !");
                    panneauParent.chargerJeux();
                    dispose();
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Saisissez des nombres valides pour les ages, joueurs et exemplaires.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JButton creerBouton(String texte, Color couleur) {
        JButton btn = new JButton(texte);
        btn.setBackground(couleur);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }
}