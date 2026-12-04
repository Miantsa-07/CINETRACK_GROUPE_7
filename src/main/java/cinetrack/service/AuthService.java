package service;

import dao.UtilisateurDAO;
import model.Utilisateur;
import java.sql.SQLException;

public class AuthService {
    private final UtilisateurDAO utilisateurDAO;

    public AuthService() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    public Utilisateur authentifier(String email, String motDePasse) throws IllegalArgumentException, SQLException {
        if (email == null || email.trim().isEmpty() || motDePasse == null || motDePasse.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email et le mot de passe sont obligatoires.");
        }

        Utilisateur user = utilisateurDAO.findByEmail(email.trim());

        // Note: Pour un vrai projet, utilisez BCrypt.checkpw(motDePasse, user.getMotDePasse())
        if (user == null || !user.getMotDePasse().equals(motDePasse)) {
            throw new IllegalArgumentException("Identifiants incorrects.");
        }

        return user;
    }
}