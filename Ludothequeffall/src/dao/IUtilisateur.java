package dao;

import metier.Utilisateur;
import java.util.List;

public interface IUtilisateur {
    List<Utilisateur> getTousLesUtilisateurs();
    boolean ajouterUtilisateur(Utilisateur u);
    boolean modifierUtilisateur(Utilisateur u);
    boolean supprimerUtilisateur(int idUtilisateur);
}