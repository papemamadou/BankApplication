package edu.isep.dbe.BankApplication.service;


import edu.isep.dbe.BankApplication.entity.Client;
import edu.isep.dbe.BankApplication.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    // Injection du repository via le constructeur
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /**
     * Récupère la liste de tous les clients
     * @return liste de clients enregistrés
     */
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Ajoute un nouveau client
     */
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    /**
     * Recherche un client par son ID
     */
    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'ID : " + id));
    }

    /**
     * Supprime un client par ID
     */
    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client non trouvé avec l'ID : " + id);
        }
        clientRepository.deleteById(id);
    }
}

