package service;

import dao.LogDAO;
import model.LogAction;
import java.sql.SQLException;
import java.util.List;

public class LogService {
    private final LogDAO logDAO;

    public LogService() {
        this.logDAO = new LogDAO();
    }

    public List<LogAction> listerLogs() throws SQLException {
        return logDAO.findAll();
    }

    public void enregistrerLog(String utilisateur, String action, String donnees, int idAction) throws SQLException {
        LogAction log = new LogAction();
        log.setIdentifiantUtilisateur(utilisateur);
        log.setAction(action);
        log.setDateHeure(java.time.LocalDateTime.now());
        log.setDonneesConcernees(donnees);
        log.setIdAction(idAction);

        logDAO.insert(log);
    }
}