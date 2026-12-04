package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import model.Utilisateur;
import service.AuthService;

import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtMotDePasse;
    @FXML private Label lblErreur;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        String email = txtEmail.getText();
        String password = txtMotDePasse.getText();

        try {
            Utilisateur user = authService.authentifier(email, password);
            afficherMessage("Connexion réussie. Bienvenue " + user.getPrenom(), false);
            // TODO: Rediriger vers la vue principale (MainController) et passer l'utilisateur en session
        } catch (IllegalArgumentException e) {
            afficherMessage(e.getMessage(), true);
        } catch (SQLException e) {
            afficherMessage("Erreur technique : " + e.getMessage(), true);
        }
    }

    private void afficherMessage(String texte, boolean estErreur) {
        lblErreur.setText(texte);
        lblErreur.setTextFill(estErreur ? Color.RED : Color.DARKGREEN);
    }
}