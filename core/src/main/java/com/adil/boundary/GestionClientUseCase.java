package com.adil.boundary;

import com.adil.domain.Client;

import java.util.List;

public interface GestionClientUseCase {

    Client createClient(Client client);

    void updateClient(Client client);

    void deleteClient(Long clientId);

    Client findByClient(Long clientId);

    List<Client> findAllClients();

}
