package com.wellsfargo.counselor.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.wellsfargo.counselor.entity.Client;
import com.wellsfargo.counselor.repository.ClientRepository;
@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // Get all clients
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // Get client by ID
    public Optional<Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }

    // Save client
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    // Delete client
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
}