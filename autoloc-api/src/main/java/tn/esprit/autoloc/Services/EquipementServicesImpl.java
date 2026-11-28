package tn.esprit.autoloc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Repositories.EquipementRepository;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import java.util.List;

@AllArgsConstructor
@Service
public class EquipementServicesImpl implements IEquipementServices {

    private final EquipementRepository equipementRepository;

    @Override
    public Equipement create(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return equipementRepository.findById(id).get();
    }

    @Override
    public List<Equipement> getEquipements() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement updateEquipement(Equipement equipement, Long id) {
        equipement.setIdEquipement(id);
        return equipementRepository.save(equipement);
    }

    @Override
    public void deleteEquipement(Long id) {
        equipementRepository.deleteById(id);
    }
}