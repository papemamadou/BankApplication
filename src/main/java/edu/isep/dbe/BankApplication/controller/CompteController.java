package edu.isep.dbe.BankApplication.controller;

import edu.isep.dbe.BankApplication.entity.Compte;
import edu.isep.dbe.BankApplication.service.CompteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comptes")
public class CompteController {
    private final CompteService compteService;

    public CompteController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping("/solde/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> getSolde(@PathVariable Long id) {
        return compteService.getById(id)
                .map(c -> ResponseEntity.ok(c.getSolde()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Compte> create(@RequestBody Compte compte) {
        return ResponseEntity.ok(compteService.create(compte));
    }

    @PostMapping("/transfere")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> transfere(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double montant) {
        try {
            compteService.transfer(fromId, toId, montant);
            return ResponseEntity.ok("Transfert réussi");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

