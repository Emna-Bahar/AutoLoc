package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IAgenceServices;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Agence")
public class AgenceRestController {
    private final IAgenceServices agenceServices;

    @PostMapping("/ajouterAgence")
    Agence ajouterAgence(@RequestBody Agence agence){
        return agenceServices.create(agence);
    }
    @GetMapping("/afficherAgence/{idAgence}")
    Agence afficherAgence(@PathVariable("idAgence") Long id) {
        return agenceServices.getAgence(id);
    }

    @GetMapping("/afficherListAgence")
    List<Agence> afficherListAgence() {
        return agenceServices.getAgences();
    }

    @PutMapping("/modifierAgence/{idAgence}")
    Agence modifierAgence(@RequestBody Agence agence, @PathVariable("idAgence") Long id) {
        return agenceServices.updateAgence(agence, id);
    }

    @DeleteMapping("/supprimerAgence/{idAgence}")
    void supprimerAgence(@PathVariable("idAgence") Long id) {
        agenceServices.deleteAgence(id);
    }


}
