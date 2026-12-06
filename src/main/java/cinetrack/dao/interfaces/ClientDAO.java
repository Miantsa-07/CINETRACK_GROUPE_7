package cinetrack.dao.interfaces;

import cinetrack.model.Client;
import java.sql.SQLException;
import java.util.List;

public interface ClientDAO {
    int ajouterClient(Client client) throws SQLException;
    List<Client> findAllActifs() throws SQLException;
    List<Client> rechercherActifs(String filtre) throws SQLException;
    boolean modifierClient(Client client) throws SQLException;
    boolean archiverClient(int idClient) throws SQLException;
}