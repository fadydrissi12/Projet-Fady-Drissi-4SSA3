package tn.esprit.fady_drissi_4ssa3.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.fady_drissi_4ssa3.entities.Client;


public interface ClientRepository extends JpaRepository<Client, Long> {
}