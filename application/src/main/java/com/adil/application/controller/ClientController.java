package com.adil.application.controller;

import com.adil.application.adapter.GestionClientUseCaseAdapter;
import com.adil.application.dto.ClientDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1/client")
public class ClientController {
    private final GestionClientUseCaseAdapter gestionClientUseCaseAdapter;

    public ClientController(GestionClientUseCaseAdapter gestionClientUseCaseAdapter) {
        this.gestionClientUseCaseAdapter = gestionClientUseCaseAdapter;
    }

    @PostMapping("/create-client")
    public ResponseEntity<ClientDTO> createClient(@RequestBody @Valid ClientDTO client) {
        return ResponseEntity.ok(this.gestionClientUseCaseAdapter.createClient(client));
    }

    @PutMapping("update-client")
    public ResponseEntity<Void> updateClient(@RequestBody @Valid ClientDTO clientDTO) {
        this.gestionClientUseCaseAdapter.updateClient(clientDTO);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/all-clients")
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        return ResponseEntity.ok(this.gestionClientUseCaseAdapter.findAllClients());
    }

    @GetMapping("/{client-id}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable("client-id") Long clientId) {
        return ResponseEntity.ok(this.gestionClientUseCaseAdapter.findByClient(clientId));
    }

    @DeleteMapping("/delete-client/{client-id}")
    public ResponseEntity<Void> deleteClientById(@PathVariable("client-id") Long clientId) {
        this.gestionClientUseCaseAdapter.deleteClient(clientId);
        return ResponseEntity.accepted().build();
    }

}
