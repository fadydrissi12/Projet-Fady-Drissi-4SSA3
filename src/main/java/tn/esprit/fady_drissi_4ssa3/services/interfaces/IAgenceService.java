package tn.esprit.fady_drissi_4ssa3.services.interfaces;

import tn.esprit.fady_drissi_4ssa3.entities.Agence;

import java.util.List;

public interface IAgenceService {

    Agence ajouterAgence(Agence agence);

    Agence updateAgence(Agence agence);

    void deleteAgence(Long id);

    Agence getAgence(Long id);

    List<Agence> getAllAgences();
}
