package cinetrack.controller;

import cinetrack.model.Client;
import cinetrack.service.ClientService;

import java.sql.SQLException;
import java.util.List;

public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    public int creerClient(Client client) throws SQLException {
        return clientService.creerClient(client);
    }

    public List<Client> listerClientsActifs() throws SQLException {
        return clientService.getClientsActifs();
    }

    public List<Client> rechercherClientsActifs(String filtre) throws SQLException {
        return clientService.rechercherClientsActifs(filtre);
    }

    public boolean modifierClient(Client client) throws SQLException {
        return clientService.modifierClient(client);
    }

    public boolean archiverClient(int idClient) throws SQLException {
        return clientService.archiverClient(idClient);
    }
}