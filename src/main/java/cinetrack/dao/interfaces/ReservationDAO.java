package cinetrack.dao;

import cinetrack.model.Reservation;
import cinetrack.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public static class CreationReservationResult {
        public final boolean succes;
        public final String message;

        public CreationReservationResult(boolean succes, String message) {
            this.succes = succes;
            this.message = message;
        }
    }

    public CreationReservationResult creerReservation(
            int idSeance,
            int idClient,
            int idTarif,
            int idPlace,
            int nombrePlaces
    ) {
        String sql = "INSERT INTO public.reservation (datereservation, nombreplaces, idseance, idclient, idtarif) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(2, nombrePlaces);
            pstmt.setInt(3, idSeance);
            pstmt.setInt(4, idClient);
            pstmt.setInt(5, idTarif);

            int lignes = pstmt.executeUpdate();
            if (lignes > 0) {
                return new CreationReservationResult(true, "Réservation créée avec succès.");
            }
            return new CreationReservationResult(false, "Aucune réservation insérée.");

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            return new CreationReservationResult(false, e.getMessage());
        }
    }

    public boolean creerReservation(Reservation res) {
        String sql = "INSERT INTO public.reservation (datereservation, nombreplaces, idseance, idclient, idtarif) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(2, res.getNombrePlaces());
            pstmt.setInt(3, res.getIdSeance());
            pstmt.setInt(4, res.getIdClient());
            pstmt.setInt(5, res.getIdTarif());

            int lignes = pstmt.executeUpdate();
            return lignes > 0;

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            return false;
        }
    }

    public boolean annulerReservation(int idReservation) {
        String sql = "DELETE FROM public.reservation WHERE idreservation = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idReservation);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            return false;
        }
    }

    public List<Reservation> getReservationsParClient(int idClient) {
        List<Reservation> liste = new ArrayList<>();
        String sql = "SELECT * FROM public.reservation WHERE idclient = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idClient);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Reservation r = new Reservation();
                    r.setIdReservation(rs.getInt("idreservation"));
                    r.setNombrePlaces(rs.getInt("nombreplaces"));
                    r.setMontantTotal(rs.getBigDecimal("montanttotal"));
                    r.setIdSeance(rs.getInt("idseance"));
                    r.setIdClient(rs.getInt("idclient"));
                    r.setIdTarif(rs.getInt("idtarif"));
                    liste.add(r);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}