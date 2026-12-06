package cinetrack.model;

import java.time.LocalDateTime;

public class LogAction {
    private int idLog;
    private String identifiantUtilisateur;
    private String action;
    private LocalDateTime dateHeure;
    private String donneesConcernees;
    private int idAction;

    public LogAction() {}

    public LogAction(int idLog, String identifiantUtilisateur, String action, LocalDateTime dateHeure, String donneesConcernees, int idAction) {
        this.idLog = idLog;
        this.identifiantUtilisateur = identifiantUtilisateur;
        this.action = action;
        this.dateHeure = dateHeure;
        this.donneesConcernees = donneesConcernees;
        this.idAction = idAction;
    }

    public int getIdLog() { return idLog; }
    public void setIdLog(int idLog) { this.idLog = idLog; }

    public String getIdentifiantUtilisateur() { return identifiantUtilisateur; }
    public void setIdentifiantUtilisateur(String identifiantUtilisateur) { this.identifiantUtilisateur = identifiantUtilisateur; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public String getDonneesConcernees() { return donneesConcernees; }
    public void setDonneesConcernees(String donneesConcernees) { this.donneesConcernees = donneesConcernees; }

    public int getIdAction() { return idAction; }
    public void setIdAction(int idAction) { this.idAction = idAction; }
}