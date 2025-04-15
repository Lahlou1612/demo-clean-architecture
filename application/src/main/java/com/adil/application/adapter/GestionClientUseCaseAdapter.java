package com.adil.application.adapter;

import com.adil.application.dto.ClientDTO;
import com.adil.application.dto.mapper.ClientDTOMapper;
import com.adil.boundary.GestionClientUseCase;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class GestionClientUseCaseAdapter {
    private final GestionClientUseCase gestionClientUseCase;
    
    private final ClientDTOMapper clientDTOMapper;

    public GestionClientUseCaseAdapter(GestionClientUseCase gestionClientUseCase, ClientDTOMapper clientDTOMapper) {
        this.gestionClientUseCase = gestionClientUseCase;
        this.clientDTOMapper = clientDTOMapper;
    }

    public ClientDTO createClient(ClientDTO clientDTO) {
        return clientDTOMapper.toDto(gestionClientUseCase.createClient(clientDTOMapper.toDomainObject(clientDTO)));
    }

    public void updateClient(ClientDTO clientDTO) {
        gestionClientUseCase.updateClient(clientDTOMapper.toDomainObject(clientDTO));
    }

    public void deleteClient(Long clientId) {
        gestionClientUseCase.deleteClient(clientId);
    }

    public ClientDTO findByClient(Long clientId) {
        return clientDTOMapper.toDto(gestionClientUseCase.findByClient(clientId));
    }

    public List<ClientDTO> findAllClients() {
        return clientDTOMapper.toDtos(gestionClientUseCase.findAllClients());
    }
}
