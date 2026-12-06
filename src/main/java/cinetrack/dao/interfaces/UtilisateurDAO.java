package cinetrack.dao.interfaces; // Adaptez si le fichier est dans le sous-dossier interfaces

import cinetrack.util.DatabaseConnection;
import cinetrack.model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    public Utilisateur findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Utilisateur WHERE mail = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUtilisateur(rs);
                }
            }
        }
        return null;
    }

    public List<Utilisateur> findAll() throws SQLException {
        List<Utilisateur> users = new ArrayList<>();
        String sql = "SELECT * FROM Utilisateur ORDER BY idUtilisateur ASC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(mapResultSetToUtilisateur(rs));
            }
        }
        return users;
    }

    public void insert(Utilisateur user) throws SQLException {
        String sql = "INSERT INTO Utilisateur (motDePasse, role, nom, prenom, contact, mail) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getMotDePasse());
            ps.setString(2, user.getRole());
            ps.setString(3, user.getNom());
            ps.setString(4, user.getPrenom());
            ps.setString(5, user.getContact());
            ps.setString(6, user.getMail());
            ps.executeUpdate();
        }
    }

    public void update(Utilisateur user) throws SQLException {
        String sql = "UPDATE Utilisateur SET motDePasse=?, role=?, nom=?, prenom=?, contact=?, mail=? WHERE idUtilisateur=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getMotDePasse());
            ps.setString(2, user.getRole());
            ps.setString(3, user.getNom());
            ps.setString(4, user.getPrenom());
            ps.setString(5, user.getContact());
            ps.setString(6, user.getMail());
            ps.setInt(7, user.getIdUtilisateur());
            ps.executeUpdate();
        }
    }

    private Utilisateur mapResultSetToUtilisateur(ResultSet rs) throws SQLException {
        return new Utilisateur(
                rs.getInt("idUtilisateur"),
                rs.getString("motDePasse"),
                rs.getString("role"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("contact"),
                rs.getString("mail")
        );
    }
}