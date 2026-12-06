package cinetrack.service;

import cinetrack.dao.interfaces.ClientDAO;
import cinetrack.model.Client;

import java.sql.SQLException;
import java.util.List;

public class ClientService {

    private final ClientDAO clientDAO;

    public ClientService(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }

    public int creerClient(Client client) throws SQLException {
        if (client == null || client.getNom() == null || client.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom du client est obligatoire.");
        }
        if (client.getPrenom() == null || client.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom du client est obligatoire.");
        }
        return clientDAO.ajouterClient(client);
    }

    public List<Client> getClientsActifs() throws SQLException {
        return clientDAO.findAllActifs();
    }

    public List<Client> rechercherClientsActifs(String filtre) throws SQLException {
        if (filtre == null || filtre.isBlank()) {
            return clientDAO.findAllActifs();
        }
        return clientDAO.rechercherActifs(filtre.trim());
    }

    public boolean modifierClient(Client client) throws SQLException {
        if (client == null || client.getIdClient() == null || client.getIdClient() <= 0) {
            throw new IllegalArgumentException("Client invalide pour modification.");
        }
        return clientDAO.modifierClient(client);
    }

    public boolean archiverClient(int idClient) throws SQLException {
        if (idClient <= 0) {
            throw new IllegalArgumentException("Identifiant client invalide.");
        }
        return clientDAO.archiverClient(idClient);
    }
}