package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import model.Utilisateur;
import service.UtilisateurService;

import java.sql.SQLException;
import java.util.List;

public class UtilisateurController {

    @FXML private TableView<Utilisateur> tblUtilisateurs;
    @FXML private TableColumn<Utilisateur, Integer> colId;
    @FXML private TableColumn<Utilisateur, String> colNom;
    @FXML private TableColumn<Utilisateur, String> colPrenom;
    @FXML private TableColumn<Utilisateur, String> colRole;
    @FXML private TableColumn<Utilisateur, String> colMail;

    @FXML private TextField txtNom;
    @FXML private TextField txtPrenom;
    @FXML private TextField txtMail;
    @FXML private TextField txtContact;
    @FXML private PasswordField txtMotDePasse;
    @FXML private ComboBox<String> cmbRole;
    @FXML private Label lblErreur;

    private final UtilisateurService utilisateurService = new UtilisateurService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idUtilisateur"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
        colMail.setCellValueFactory(new PropertyValueFactory<>("mail"));

        cmbRole.setItems(FXCollections.observableArrayList("Administrateur", "Caissier"));
        rafraichirTable();
    }

    @FXML
    private void handleEnregistrer() {
        String nom = txtNom.getText();
        String prenom = txtPrenom.getText();
        String mail = txtMail.getText();
        String contact = txtContact.getText();
        String password = txtMotDePasse.getText();
        String role = cmbRole.getValue();

        if (role == null) {
            afficherMessage("Veuillez sélectionner un rôle.", true);
            return;
        }

        try {
            utilisateurService.ajouterUtilisateur(password, role, nom, prenom, contact, mail);
            afficherMessage("Utilisateur ajouté avec succès !", false);
            viderChamps();
            rafraichirTable();
        } catch (IllegalArgumentException e) {
            afficherMessage(e.getMessage(), true);
        } catch (SQLException e) {
            afficherMessage("Erreur BDD : " + e.getMessage(), true);
        }
    }

    private void rafraichirTable() {
        try {
            List<Utilisateur> liste = utilisateurService.listerUtilisateurs();
            ObservableList<Utilisateur> observableList = FXCollections.observableArrayList(liste);
            tblUtilisateurs.setItems(observableList);
        } catch (SQLException e) {
            afficherMessage("Impossible de charger les utilisateurs : " + e.getMessage(), true);
        }
    }

    private void viderChamps() {
        txtNom.clear();
        txtPrenom.clear();
        txtMail.clear();
        txtContact.clear();
        txtMotDePasse.clear();
        cmbRole.setValue(null);
    }

    private void afficherMessage(String texte, boolean estErreur) {
        lblErreur.setText(texte);
        lblErreur.setTextFill(estErreur ? Color.RED : Color.DARKGREEN);
    }
}