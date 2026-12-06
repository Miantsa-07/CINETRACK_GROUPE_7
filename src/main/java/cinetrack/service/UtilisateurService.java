package cinetrack.service;

import cinetrack.dao.UtilisateurDAO; // J'ai ajouté "cinetrack."
import cinetrack.model.Utilisateur;  // J'ai ajouté "cinetrack."
import java.sql.SQLException;
import java.util.List;

public class UtilisateurService {
    private final UtilisateurDAO utilisateurDAO;

    public UtilisateurService() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    public List<Utilisateur> listerUtilisateurs() throws SQLException {
        return utilisateurDAO.findAll();
    }

    public void ajouterUtilisateur(String motDePasse, String role, String nom, String prenom, String contact, String mail)
            throws IllegalArgumentException, SQLException {
        if (nom == null || nom.trim().isEmpty()) throw new IllegalArgumentException("Le nom est obligatoire.");
        if (mail == null || mail.trim().isEmpty()) throw new IllegalArgumentException("L'email est obligatoire.");
        if (motDePasse == null || motDePasse.trim().isEmpty()) throw new IllegalArgumentException("Le mot de passe est obligatoire.");

        Utilisateur user = new Utilisateur(motDePasse, role, nom.trim(), prenom.trim(), contact, mail.trim());
        utilisateurDAO.insert(user);
    }

    public void modifierUtilisateur(Utilisateur user) throws IllegalArgumentException, SQLException {
        if (user.getNom() == null || user.getNom().trim().isEmpty()) throw new IllegalArgumentException("Le nom est obligatoire.");
        utilisateurDAO.update(user);
    }
}