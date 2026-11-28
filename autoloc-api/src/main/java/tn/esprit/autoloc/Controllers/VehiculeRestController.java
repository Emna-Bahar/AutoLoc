package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IVehiculeServices;
import tn.esprit.autoloc.domain.Vehicule;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Vehicule")
public class VehiculeRestController {

    private final IVehiculeServices vehiculeServices;

    @PostMapping("/ajouterVehicule")
    Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeServices.create(vehicule);
    }

    @GetMapping("/afficherVehicule/{idVehicule}")
    Vehicule afficherVehicule(@PathVariable("idVehicule") Long id) {
        return vehiculeServices.getVehicule(id);
    }

    @GetMapping("/afficherListVehicule")
    List<Vehicule> afficherListVehicule() {
        return vehiculeServices.getVehicules();
    }

    @PutMapping("/modifierVehicule/{idVehicule}")
    Vehicule modifierVehicule(@RequestBody Vehicule vehicule, @PathVariable("idVehicule") Long id) {
        return vehiculeServices.updateVehicule(vehicule, id);
    }

    @DeleteMapping("/supprimerVehicule/{idVehicule}")
    void supprimerVehicule(@PathVariable("idVehicule") Long id) {
        vehiculeServices.deleteVehicule(id);
    }
}