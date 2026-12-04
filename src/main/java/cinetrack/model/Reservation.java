package cinetrack.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Reservation {
    private Integer idReservation;
    private LocalDateTime dateReservation;
    private Integer nombrePlaces;
    private BigDecimal montantTotal;
    private String codeBillet;
    private Boolean isDeleted;
    private LocalDateTime dateSuppression;
    private Integer idClient;
    private Integer idSeance;
    private Integer idTarif;
    private Integer idPlace;

    public Integer getIdReservation() { return idReservation; }
    public void setIdReservation(Integer idReservation) { this.idReservation = idReservation; }

    public LocalDateTime getDateReservation() { return dateReservation; }
    public void setDateReservation(LocalDateTime dateReservation) { this.dateReservation = dateReservation; }

    public Integer getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(Integer nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public BigDecimal getMontantTotal() { return montantTotal; }
    public void setMontantTotal(BigDecimal montantTotal) { this.montantTotal = montantTotal; }

    public String getCodeBillet() { return codeBillet; }
    public void setCodeBillet(String codeBillet) { this.codeBillet = codeBillet; }

    public Boolean getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }

    public LocalDateTime getDateSuppression() { return dateSuppression; }
    public void setDateSuppression(LocalDateTime dateSuppression) { this.dateSuppression = dateSuppression; }

    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }

    public Integer getIdSeance() { return idSeance; }
    public void setIdSeance(Integer idSeance) { this.idSeance = idSeance; }

    public Integer getIdTarif() { return idTarif; }
    public void setIdTarif(Integer idTarif) { this.idTarif = idTarif; }

    public Integer getIdPlace() { return idPlace; }
    public void setIdPlace(Integer idPlace) { this.idPlace = idPlace; }
}