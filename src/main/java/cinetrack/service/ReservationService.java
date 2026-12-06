package cinetrack.service;

import cinetrack.dao.ReservationDAO;

import java.sql.SQLException;

public class ReservationService {

    private final ReservationDAO reservationDAO;

    public ReservationService(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
    }

    public ReservationDAO.CreationReservationResult reserver(
            int idSeance,
            int idClient,
            int idTarif,
            int idPlace,
            int nombrePlaces
    ) throws SQLException {

        if (idSeance <= 0 || idClient <= 0 || idTarif <= 0 || idPlace <= 0) {
            throw new IllegalArgumentException("Séance, client, tarif et place doivent être renseignés.");
        }
        if (nombrePlaces <= 0) {
            throw new IllegalArgumentException("Le nombre de places doit être supérieur à 0.");
        }

        return reservationDAO.creerReservation(idSeance, idClient, idTarif, idPlace, nombrePlaces);
    }

    public boolean annuler(int idReservation) throws SQLException {
        if (idReservation <= 0) {
            throw new IllegalArgumentException("Identifiant de réservation invalide.");
        }
        return reservationDAO.annulerReservation(idReservation);
    }
}