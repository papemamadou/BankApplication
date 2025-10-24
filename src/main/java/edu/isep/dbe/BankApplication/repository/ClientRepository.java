package edu.isep.dbe.BankApplication.repository;

import edu.isep.dbe.BankApplication.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
