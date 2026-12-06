package cinetrack.dao.impl;

import cinetrack.dao.interfaces.ClientDAO;
import cinetrack.model.Client;
import cinetrack.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClientDAOImpl implements ClientDAO {

    @Override
    public int ajouterClient(Client client) throws SQLException {
        String sql = "INSERT INTO public.client (nom, prenom, telephone, email, is_deleted, date_suppression) " +
                "VALUES (?, ?, ?, ?, FALSE, NULL)";

        String coord = client.getCoordonnees() == null ? "" : client.getCoordonnees().trim();
        String email = coord.contains("@") ? coord : null;
        String telephone = coord.contains("@") ? null : (coord.isEmpty() ? null : coord);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getPrenom());
            pstmt.setString(3, telephone);
            pstmt.setString(4, email);

            pstmt.executeUpdate();

            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    client.setIdClient(id);
                    return id;
                }
            }
            return 0;
        }
    }

    @Override
    public List<Client> findAllActifs() throws SQLException {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT idclient, nom, prenom, telephone, email " +
                "FROM public.client WHERE is_deleted = FALSE ORDER BY idclient ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                clients.add(mapClient(rs));
            }
        }
        return clients;
    }

    @Override
    public List<Client> rechercherActifs(String filtre) throws SQLException {
        List<Client> clients = new ArrayList<>();
        String pattern = "%" + (filtre == null ? "" : filtre.trim()) + "%";
        String sql = "SELECT idclient, nom, prenom, telephone, email " +
                "FROM public.client " +
                "WHERE is_deleted = FALSE " +
                "AND (nom ILIKE ? OR prenom ILIKE ? OR COALESCE(email, '') ILIKE ? OR COALESCE(telephone, '') ILIKE ?) " +
                "ORDER BY idclient ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);
            pstmt.setString(3, pattern);
            pstmt.setString(4, pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    clients.add(mapClient(rs));
                }
            }
        }
        return clients;
    }

    @Override
    public boolean modifierClient(Client client) throws SQLException {
        String sql = "UPDATE public.client " +
                "SET nom = ?, prenom = ?, telephone = ?, email = ? " +
                "WHERE idclient = ?";

        String coord = client.getCoordonnees() == null ? "" : client.getCoordonnees().trim();
        String email = coord.contains("@") ? coord : null;
        String telephone = coord.contains("@") ? null : (coord.isEmpty() ? null : coord);

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, client.getNom());
            pstmt.setString(2, client.getPrenom());
            pstmt.setString(3, telephone);
            pstmt.setString(4, email);
            pstmt.setInt(5, client.getIdClient());

            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean archiverClient(int idClient) throws SQLException {
        String sql = "UPDATE public.client " +
                "SET is_deleted = TRUE, date_suppression = ? " +
                "WHERE idclient = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(2, idClient);

            return pstmt.executeUpdate() > 0;
        }
    }

    private Client mapClient(ResultSet rs) throws SQLException {
        Client client = new Client();
        client.setIdClient(rs.getInt("idclient"));
        client.setNom(rs.getString("nom"));
        client.setPrenom(rs.getString("prenom"));

        String tel = rs.getString("telephone");
        String mail = rs.getString("email");
        if (mail != null && !mail.isBlank() && tel != null && !tel.isBlank()) {
            client.setCoordonnees(mail + " / " + tel);
        } else if (mail != null && !mail.isBlank()) {
            client.setCoordonnees(mail);
        } else if (tel != null && !tel.isBlank()) {
            client.setCoordonnees(tel);
        } else {
            client.setCoordonnees(null);
        }
        return client;
    }
}