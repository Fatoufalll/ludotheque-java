package metier;

public class Jeu {

    private int    idJeu;
    private String nom;
    private String description;
    private int    ageMin;
    private int    ageMax;
    private int    nbJoueursMin;
    private int    nbJoueursMax;
    private int    idType;
    private String typeLibelle;
    private int    nbExemplaires;

    public Jeu() {}

    public Jeu(String nom, String description, int ageMin, int ageMax,
               int nbJoueursMin, int nbJoueursMax, int idType, int nbExemplaires) {
        this.nom           = nom;
        this.description   = description;
        this.ageMin        = ageMin;
        this.ageMax        = ageMax;
        this.nbJoueursMin  = nbJoueursMin;
        this.nbJoueursMax  = nbJoueursMax;
        this.idType        = idType;
        this.nbExemplaires = nbExemplaires;
    }

    public Jeu(int idJeu, String nom, String description, int ageMin, int ageMax,
               int nbJoueursMin, int nbJoueursMax, int idType, String typeLibelle, int nbExemplaires) {
        this.idJeu         = idJeu;
        this.nom           = nom;
        this.description   = description;
        this.ageMin        = ageMin;
        this.ageMax        = ageMax;
        this.nbJoueursMin  = nbJoueursMin;
        this.nbJoueursMax  = nbJoueursMax;
        this.idType        = idType;
        this.typeLibelle   = typeLibelle;
        this.nbExemplaires = nbExemplaires;
    }

    public int    getIdJeu()         { return idJeu; }
    public String getNom()           { return nom; }
    public String getDescription()   { return description; }
    public int    getAgeMin()        { return ageMin; }
    public int    getAgeMax()        { return ageMax; }
    public int    getNbJoueursMin()  { return nbJoueursMin; }
    public int    getNbJoueursMax()  { return nbJoueursMax; }
    public int    getIdType()        { return idType; }
    public String getTypeLibelle()   { return typeLibelle; }
    public int    getNbExemplaires() { return nbExemplaires; }

    public void setIdJeu(int v)          { idJeu = v; }
    public void setNom(String v)         { nom = v; }
    public void setDescription(String v) { description = v; }
    public void setAgeMin(int v)         { ageMin = v; }
    public void setAgeMax(int v)         { ageMax = v; }
    public void setNbJoueursMin(int v)   { nbJoueursMin = v; }
    public void setNbJoueursMax(int v)   { nbJoueursMax = v; }
    public void setIdType(int v)         { idType = v; }
    public void setTypeLibelle(String v) { typeLibelle = v; }
    public void setNbExemplaires(int v)  { nbExemplaires = v; }

    @Override
    public String toString() {
        return nom + " (" + ageMin + "-" + ageMax + " ans)";
    }
}