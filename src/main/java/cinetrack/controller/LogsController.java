package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.LogAction;
import service.LogService;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class LogsController {

    @FXML private TableView<LogAction> tblLogs;
    @FXML private TableColumn<LogAction, LocalDateTime> colDate;
    @FXML private TableColumn<LogAction, String> colUtilisateur;
    @FXML private TableColumn<LogAction, String> colAction;
    @FXML private TableColumn<LogAction, String> colDonnees;

    @FXML private TextField txtRecherche;
    @FXML private ComboBox<String> cmbAction;
    @FXML private DatePicker dpDate;

    private final LogService logService = new LogService();

    @FXML
    public void initialize() {
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateHeure"));
        colUtilisateur.setCellValueFactory(new PropertyValueFactory<>("identifiantUtilisateur"));
        colAction.setCellValueFactory(new PropertyValueFactory<>("action"));
        colDonnees.setCellValueFactory(new PropertyValueFactory<>("donneesConcernees"));

        chargerLogs();
    }

    private void chargerLogs() {
        try {
            List<LogAction> logs = logService.listerLogs();
            ObservableList<LogAction> observableList = FXCollections.observableArrayList(logs);
            tblLogs.setItems(observableList);
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur chargement logs : " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleFiltrer() {
        try {
            List<LogAction> tousLesLogs = logService.listerLogs();
            String recherche = txtRecherche.getText() != null ? txtRecherche.getText().toLowerCase() : "";
            String actionFiltre = cmbAction.getValue();
            LocalDateTime dateFiltre = dpDate.getValue() != null ? dpDate.getValue().atStartOfDay() : null;

            List<LogAction> filtres = tousLesLogs.stream()
                    .filter(log -> {
                        boolean matchRecherche = recherche.isEmpty() ||
                                (log.getIdentifiantUtilisateur() != null && log.getIdentifiantUtilisateur().toLowerCase().contains(recherche)) ||
                                (log.getDonneesConcernees() != null && log.getDonneesConcernees().toLowerCase().contains(recherche));

                        boolean matchAction = actionFiltre == null || actionFiltre.equals(log.getAction());

                        boolean matchDate = dateFiltre == null ||
                                (log.getDateHeure() != null && log.getDateHeure().toLocalDate().isEqual(dateFiltre.toLocalDate()));

                        return matchRecherche && matchAction && matchDate;
                    })
                    .collect(Collectors.toList());

            tblLogs.setItems(FXCollections.observableArrayList(filtres));
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur filtre logs : " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleExport() {
        // Logique d'export PDF/CSV à implémenter selon vos besoins (ExportService)
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Fonction d'export à implémenter.");
        alert.showAndWait();
    }
}
