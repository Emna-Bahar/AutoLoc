package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

public interface IEquipementServices {
    Equipement create(Equipement equipement);
    Equipement getEquipement(Long id);
    List<Equipement> getEquipements();
    Equipement updateEquipement(Equipement equipement, Long id);
    void deleteEquipement(Long id);
}
