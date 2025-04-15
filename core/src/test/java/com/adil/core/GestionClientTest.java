package com.adil.core;

import com.adil.boundary.ClientProvider;
import com.adil.domain.Client;
import com.adil.usecase.GestionClient;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.co.jemos.podam.api.PodamFactoryImpl;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GestionClientTest {

    @Mock
    private ClientProvider clientProvider;


    @InjectMocks
    private GestionClient gestionClient;

    @Spy
    private PodamFactoryImpl podamFactory;

    @BeforeEach
    void setUp() {
        podamFactory.getStrategy().setDefaultNumberOfCollectionElements(2);
        podamFactory.getStrategy().setMemoization(true);
    }

    @Test
    void shouldCreateClient() {
        // Given
        Client client = podamFactory.manufacturePojo(Client.class);

        when(clientProvider.createClient(any())).thenReturn(client);

        // When
        Client result = this.gestionClient.createClient(client);

        // Then
        Assertions.assertThat(result.getId()).isEqualTo(client.getId());
        Assertions.assertThat(result.getFirstname()).isEqualTo(client.getFirstname());

    }

    @Test
    void shouldUpdateClient() {
        // Given
        Client client = podamFactory.manufacturePojo(Client.class);

        doNothing().when(clientProvider).updateClient(any());

        // When
        gestionClient.updateClient(client);

        // Then
        verify(clientProvider, times(1)).updateClient(any());

    }

    @Test
    void shouldFindClientById() {
        // Given
        Client client = podamFactory.manufacturePojo(Client.class);

        when(clientProvider.findByClientId(anyLong())).thenReturn(client);

        // When
        Client result = this.gestionClient.findByClient(client.getId());

        // Then
        Assertions.assertThat(client).isEqualTo(result);
    }

    @Test
    void shouldFindAllClients() {
        // Given
        List<Client> clients = podamFactory.manufacturePojo(ArrayList.class, Client.class);

        when(clientProvider.findAllClients()).thenReturn(clients);

        // When
        List<Client> result = this.gestionClient.findAllClients();

        // Then
        Assertions.assertThat(clients).isEqualTo(result);
    }

    @Test
    void shouldDeleteClient() {
        // When
        doNothing().when(clientProvider).deleteClient(anyLong());

        this.gestionClient.deleteClient(1L);

        // Then
        verify(clientProvider, times(1)).deleteClient(1L);
    }
}
