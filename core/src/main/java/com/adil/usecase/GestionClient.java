package com.adil.usecase;

import com.adil.boundary.ClientProvider;
import com.adil.boundary.GestionClientUseCase;
import com.adil.domain.Client;

import java.util.List;

public class GestionClient implements GestionClientUseCase {

    private final ClientProvider clientProvider;

    public GestionClient(ClientProvider clientProvider) {
        this.clientProvider = clientProvider;
    }

    @Override
    public Client createClient(Client client) {
        return clientProvider.createClient(client);
    }

    @Override
    public void updateClient(Client client) {
        clientProvider.updateClient(client);
    }

    @Override
    public void deleteClient(Long clientId) {
        clientProvider.deleteClient(clientId);
    }

    @Override
    public Client findByClient(Long clientId) {
        return clientProvider.findByClientId(clientId);
    }

    @Override
    public List<Client> findAllClients() {
        return clientProvider.findAllClients();
    }
}
