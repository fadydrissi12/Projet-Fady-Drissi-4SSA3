package tn.esprit.fady_drissi_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fady_drissi_4ssa3.entities.Agence;
import tn.esprit.fady_drissi_4ssa3.repositories.AgenceRepository;
import tn.esprit.fady_drissi_4ssa3.services.interfaces.IAgenceService;

import java.util.List;

@AllArgsConstructor
@Service
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence getAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agence introuvable : " + id));
    }

    @Override
    public List<Agence> getAllAgences() {
        return agenceRepository.findAll();
    }
}
