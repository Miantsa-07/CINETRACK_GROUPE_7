package cinetrack.model;

public class Client {
    private Integer idClient;
    private String nom;
    private String prenom;
    private String coordonnees;

    public Client() {
    }

    public Client(Integer idClient, String nom, String prenom, String coordonnees) {
        this.idClient = idClient;
        this.nom = nom;
        this.prenom = prenom;
        this.coordonnees = coordonnees;
    }

    public Integer getIdClient() {
        return idClient;
    }

    public void setIdClient(Integer idClient) {
        this.idClient = idClient;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getCoordonnees() {
        return coordonnees;
    }

    public void setCoordonnees(String coordonnees) {
        this.coordonnees = coordonnees;
    }

    public String getNomComplet() {
        String p = prenom == null ? "" : prenom.trim();
        String n = nom == null ? "" : nom.trim();
        return (p + " " + n).trim();
    }
}