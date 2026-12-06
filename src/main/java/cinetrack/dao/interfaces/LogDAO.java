package cinetrack.dao.interfaces; // Bon package selon votre dossier

import cinetrack.model.LogAction; // Bon import pour LogAction
import cinetrack.util.DatabaseConnection; // Bon import pour DatabaseConnection

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LogDAO {

    public List<LogAction> findAll() throws SQLException {
        List<LogAction> logs = new ArrayList<>();
        String sql = "SELECT l.*, a.nomAction FROM Log l JOIN Action a ON l.idAction = a.idAction ORDER BY l.dateHeure DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                LogAction log = new LogAction(
                        rs.getInt("idLog"),
                        rs.getString("identifiantUtilisateur"),
                        rs.getString("nomAction"),
                        rs.getTimestamp("dateHeure").toLocalDateTime(),
                        rs.getString("donneesConcernees"),
                        rs.getInt("idAction")
                );
                logs.add(log);
            }
        }
        return logs;
    }

    public void insert(LogAction log) throws SQLException {
        String sql = "INSERT INTO Log (identifiantUtilisateur, action, dateHeure, donneesConcernees, idAction) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, log.getIdentifiantUtilisateur());
            ps.setString(2, log.getAction());
            ps.setTimestamp(3, java.sql.Timestamp.valueOf(log.getDateHeure()));
            ps.setString(4, log.getDonneesConcernees());
            ps.setInt(5, log.getIdAction());

            ps.executeUpdate();
        }
    }
}