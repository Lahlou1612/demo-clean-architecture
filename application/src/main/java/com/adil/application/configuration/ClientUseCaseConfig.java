package com.adil.application.configuration;

import com.adil.boundary.ClientProvider;
import com.adil.boundary.GestionClientUseCase;
import com.adil.usecase.GestionClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClientUseCaseConfig {

    @Bean
    GestionClientUseCase gestionClientUseCase(final ClientProvider clientProvider) {
        return new GestionClient(clientProvider);
    }
}
