package cinetrack.controller;

import java.sql.SQLException;

public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    public ReservationDAO.CreationReservationResult creerReservation(
            int idSeance,
            int idClient,
            int idTarif,
            int idPlace,
            int nombrePlaces
    ) throws SQLException {
        return reservationService.reserver(idSeance, idClient, idTarif, idPlace, nombrePlaces);
    }

    public boolean annulerReservation(int idReservation) throws SQLException {
        return reservationService.annuler(idReservation);
    }
}