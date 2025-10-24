package edu.isep.dbe.BankApplication.service;


import edu.isep.dbe.BankApplication.entity.Compte;
import edu.isep.dbe.BankApplication.repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CompteService {
    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    public Compte create(Compte compte) {
        return compteRepository.save(compte);
    }

    public Optional<Compte> getById(Long id) {
        return compteRepository.findById(id);
    }

    public void transfer(Long fromId, Long toId, double montant) {
        Compte from = compteRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Compte source non trouvé"));
        Compte to = compteRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Compte destinataire non trouvé"));

        if (from.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant");
        }

        from.setSolde(from.getSolde() - montant);
        to.setSolde(to.getSolde() + montant);
        compteRepository.save(from);
        compteRepository.save(to);
    }
}

