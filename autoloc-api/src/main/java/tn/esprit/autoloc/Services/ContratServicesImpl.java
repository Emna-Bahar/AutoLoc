package tn.esprit.autoloc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Repositories.ContratRepository;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import java.util.List;

@AllArgsConstructor
@Service
public class ContratServicesImpl implements IContratServices{
    private final ContratRepository contratRepository;

    public Contrat create(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    public Contrat getContrat(Long id) {
        return contratRepository.findById(id).get();
    }

    public List<Contrat> getContrats() {
        return contratRepository.findAll();
    }

    public Contrat updateContrat(Contrat contrat, Long id) {
        contrat.setIdContrat(id);
        return contratRepository.save(contrat);
    }

    public void deleteContrat(Long id) {
        contratRepository.deleteById(id);
    }
}
