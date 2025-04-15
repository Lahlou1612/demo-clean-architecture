package com.adil.data.provider;

import com.adil.adapter.ClientAdapter;
import com.adil.boundary.ClientProvider;
import com.adil.data.entity.ClientEntity;
import com.adil.data.repository.ClientRepository;
import com.adil.domain.Client;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Transactional
public class ClientDatabaseProvider implements ClientProvider {

    private final ClientRepository clientRepository;
    private final ClientAdapter clientAdapter;

    public ClientDatabaseProvider(ClientRepository clientRepository, ClientAdapter clientAdapter) {
        this.clientRepository = clientRepository;
        this.clientAdapter = clientAdapter;
    }

    @Override
    public Client createClient(Client client) {
        var clientEntity = clientAdapter.toJpaEntity(client);
        return clientAdapter.toDomain(clientRepository.saveAndFlush(clientEntity));
    }

    @Override
    public void updateClient(Client client) {
        var clientEntity = clientRepository.findById(client.getId())
                .orElseThrow(EntityNotFoundException::new);
        merge(client, clientEntity);
        clientRepository.save(clientEntity);
    }

    private void merge(Client client, ClientEntity clientEntity) {
        clientEntity.setFirstname(client.getFirstname());
        clientEntity.setLastname(client.getLastname());
        clientEntity.setEmail(client.getEmail());
        clientEntity.setAdresse(client.getAdresse());
    }

    @Override
    public void deleteClient(Long clientId) {
        clientRepository.deleteById(clientId);
    }

    @Override
    public Client findByClientId(Long clientId) {

        Optional<ClientEntity> clientEntity = clientRepository.findById(clientId);
        if (clientEntity.isEmpty()) {
            throw new EntityNotFoundException("Client introuvable avec l'ID:: " + clientId);
        }
        return clientAdapter.toDomain(clientEntity.get());
    }

    @Override
    public List<Client> findAllClients() {
        List<ClientEntity> clientEntities = clientRepository.findAll();

        return clientAdapter.toDomainObjects(clientEntities);
    }
}
