package dao;

import metier.Jeu;
import java.util.List;

public interface IJeu {
    List<Jeu> getTousLesJeux();
    List<Jeu> rechercherJeux(int age, int nbJoueurs, int idType);
    boolean ajouterJeu(Jeu jeu);
    boolean modifierJeu(Jeu jeu);
    boolean supprimerJeu(int idJeu);
}