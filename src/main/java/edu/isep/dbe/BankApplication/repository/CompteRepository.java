package edu.isep.dbe.BankApplication.repository;

import edu.isep.dbe.BankApplication.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
