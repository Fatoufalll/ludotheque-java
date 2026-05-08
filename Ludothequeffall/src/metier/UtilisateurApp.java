package metier;

/**
 * Classe metier representant un compte utilisateur de l'application.
 * Correspond a la table "utilisateur_app" dans la base de donnees.
 * Permet de gerer l'authentification et les droits d'acces.
 */
public class UtilisateurApp {

    private int    idUtilisateurApp;
    private String login;
    private String motDePasse;
    private String role; // "gestionnaire" ou "animateur"

    public UtilisateurApp() {}

    public UtilisateurApp(int idUtilisateurApp, String login, String motDePasse, String role) {
        this.idUtilisateurApp = idUtilisateurApp;
        this.login            = login;
        this.motDePasse       = motDePasse;
        this.role             = role;
    }

    public int    getIdUtilisateurApp() { return idUtilisateurApp; }
    public String getLogin()            { return login; }
    public String getMotDePasse()       { return motDePasse; }
    public String getRole()             { return role; }

    public void setIdUtilisateurApp(int v) { idUtilisateurApp = v; }
    public void setLogin(String v)         { login = v; }
    public void setMotDePasse(String v)    { motDePasse = v; }
    public void setRole(String v)          { role = v; }

    // Verifie si l'utilisateur est gestionnaire
    public boolean estGestionnaire() {
        return "gestionnaire".equals(role);
    }

    // Verifie si l'utilisateur est animateur
    public boolean estAnimateur() {
        return "animateur".equals(role);
    }

    @Override
    public String toString() {
        return login + " (" + role + ")";
    }
}