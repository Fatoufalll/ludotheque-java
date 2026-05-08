package metier;

public class Utilisateur {

    private int    idUtilisateur;
    private String nom;
    private String prenom;
    private String dateNaissance;
    private String telephone;

    public Utilisateur() {}

    public Utilisateur(String nom, String prenom, String dateNaissance, String telephone) {
        this.nom           = nom;
        this.prenom        = prenom;
        this.dateNaissance = dateNaissance;
        this.telephone     = telephone;
    }

    public Utilisateur(int idUtilisateur, String nom, String prenom, String dateNaissance, String telephone) {
        this.idUtilisateur = idUtilisateur;
        this.nom           = nom;
        this.prenom        = prenom;
        this.dateNaissance = dateNaissance;
        this.telephone     = telephone;
    }

    public int    getIdUtilisateur() { return idUtilisateur; }
    public String getNom()           { return nom; }
    public String getPrenom()        { return prenom; }
    public String getDateNaissance() { return dateNaissance; }
    public String getTelephone()     { return telephone; }

    public void setIdUtilisateur(int v)    { idUtilisateur = v; }
    public void setNom(String v)           { nom = v; }
    public void setPrenom(String v)        { prenom = v; }
    public void setDateNaissance(String v) { dateNaissance = v; }
    public void setTelephone(String v)     { telephone = v; }

    @Override
    public String toString() {
        return prenom + " " + nom;
    }
}