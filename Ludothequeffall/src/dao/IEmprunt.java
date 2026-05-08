package dao;

import metier.Emprunt;
import java.util.List;

public interface IEmprunt {
    List<Emprunt> getEmpruntsEnCours();
    boolean ajouterEmprunt(Emprunt emprunt);
    boolean enregistrerRetour(int idEmprunt, String dateRetourEffective);
}