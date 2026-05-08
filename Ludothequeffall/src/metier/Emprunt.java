package metier;

public class Emprunt {

    private int    idEmprunt;
    private int    idUtilisateur;
    private int    idJeu;
    private String dateEmprunt;
    private String dateRetourPrevue;
    private String dateRetourEffective;
    private String nomUtilisateur;
    private String prenomUtilisateur;
    private String nomJeu;

    public Emprunt() {}

    public Emprunt(int idUtilisateur, int idJeu, String dateEmprunt, String dateRetourPrevue) {
        this.idUtilisateur    = idUtilisateur;
        this.idJeu            = idJeu;
        this.dateEmprunt      = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Emprunt(int idEmprunt, int idUtilisateur, int idJeu,
                   String dateEmprunt, String dateRetourPrevue, String dateRetourEffective,
                   String nomUtilisateur, String prenomUtilisateur, String nomJeu) {
        this.idEmprunt           = idEmprunt;
        this.idUtilisateur       = idUtilisateur;
        this.idJeu               = idJeu;
        this.dateEmprunt         = dateEmprunt;
        this.dateRetourPrevue    = dateRetourPrevue;
        this.dateRetourEffective = dateRetourEffective;
        this.nomUtilisateur      = nomUtilisateur;
        this.prenomUtilisateur   = prenomUtilisateur;
        this.nomJeu              = nomJeu;
    }

    public int    getIdEmprunt()           { return idEmprunt; }
    public int    getIdUtilisateur()       { return idUtilisateur; }
    public int    getIdJeu()               { return idJeu; }
    public String getDateEmprunt()         { return dateEmprunt; }
    public String getDateRetourPrevue()    { return dateRetourPrevue; }
    public String getDateRetourEffective() { return dateRetourEffective; }
    public String getNomUtilisateur()      { return nomUtilisateur; }
    public String getPrenomUtilisateur()   { return prenomUtilisateur; }
    public String getNomJeu()              { return nomJeu; }

    public void setIdEmprunt(int v)                 { idEmprunt = v; }
    public void setIdUtilisateur(int v)             { idUtilisateur = v; }
    public void setIdJeu(int v)                     { idJeu = v; }
    public void setDateEmprunt(String v)            { dateEmprunt = v; }
    public void setDateRetourPrevue(String v)       { dateRetourPrevue = v; }
    public void setDateRetourEffective(String v)    { dateRetourEffective = v; }
    public void setNomUtilisateur(String v)         { nomUtilisateur = v; }
    public void setPrenomUtilisateur(String v)      { prenomUtilisateur = v; }
    public void setNomJeu(String v)                 { nomJeu = v; }

    public boolean estEnRetard() {
        if (dateRetourEffective != null && !dateRetourEffective.isEmpty()) return false;
        String aujourd_hui = java.time.LocalDate.now().toString();
        return dateRetourPrevue != null && dateRetourPrevue.compareTo(aujourd_hui) < 0;
    }
}