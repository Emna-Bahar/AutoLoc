package tn.esprit.autoloc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Repositories.AgenceRepository;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import java.util.List;

@Service
@AllArgsConstructor
public class AgenceServicesImpl implements IAgenceServices{
    private final AgenceRepository agenceRepository;

    public Agence create(Agence agence) {
        return agenceRepository.save(agence);
    }

    public Agence getAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }

    public Agence updateAgence(Agence agence, Long id) {
        agence.setIdAgence(id);
        return agenceRepository.save(agence);
    }

    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }
}
