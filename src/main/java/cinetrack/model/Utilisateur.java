package cinetrack.model;

public class Utilisateur {
    private int idUtilisateur;
    private String motDePasse;
    private String role;
    private String nom;
    private String prenom;
    private String contact;
    private String mail;

    public Utilisateur() {}

    public Utilisateur(int idUtilisateur, String motDePasse, String role, String nom, String prenom, String contact, String mail) {
        this.idUtilisateur = idUtilisateur;
        this.motDePasse = motDePasse;
        this.role = role;
        this.nom = nom;
        this.prenom = prenom;
        this.contact = contact;
        this.mail = mail;
    }

    public Utilisateur(String motDePasse, String role, String nom, String prenom, String contact, String mail) {
        this.motDePasse = motDePasse;
        this.role = role;
        this.nom = nom;
        this.prenom = prenom;
        this.contact = contact;
        this.mail = mail;
    }

    public int getIdUtilisateur() { return idUtilisateur; }
    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }
}