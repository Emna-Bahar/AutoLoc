package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IEquipementServices;
import tn.esprit.autoloc.domain.Equipement;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Equipement")
public class EquipementRestController {

    private final IEquipementServices equipementServices;

    @PostMapping("/ajouterEquipement")
    Equipement ajouterEquipement(@RequestBody Equipement equipement) {
        return equipementServices.create(equipement);
    }

    @GetMapping("/afficherEquipement/{idEquipement}")
    Equipement afficherEquipement(@PathVariable("idEquipement") Long id) {
        return equipementServices.getEquipement(id);
    }

    @GetMapping("/afficherListEquipement")
    List<Equipement> afficherListEquipement() {
        return equipementServices.getEquipements();
    }

    @PutMapping("/modifierEquipement/{idEquipement}")
    Equipement modifierEquipement(@RequestBody Equipement equipement, @PathVariable("idEquipement") Long id) {
        return equipementServices.updateEquipement(equipement, id);
    }

    @DeleteMapping("/supprimerEquipement/{idEquipement}")
    void supprimerEquipement(@PathVariable("idEquipement") Long id) {
        equipementServices.deleteEquipement(id);
    }
}