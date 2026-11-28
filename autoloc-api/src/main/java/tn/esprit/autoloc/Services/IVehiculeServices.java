package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeServices {
    Vehicule create(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    List<Vehicule> getVehicules();
    Vehicule updateVehicule(Vehicule vehicule, Long id);
    void deleteVehicule(Long id);
}
