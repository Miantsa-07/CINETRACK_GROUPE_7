package cinetrack.model;

import java.math.BigDecimal;

public class Tarif {
    private Integer idTarif;
    private String libelle;
    private BigDecimal prixUnitaire;

    // Getters et Setters
    public Integer getIdTarif() { return idTarif; }
    public void setIdTarif(Integer idTarif) { this.idTarif = idTarif; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(BigDecimal prixUnitaire) { this.prixUnitaire = prixUnitaire; }
}