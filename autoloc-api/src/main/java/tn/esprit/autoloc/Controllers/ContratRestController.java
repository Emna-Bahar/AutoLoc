package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IContratServices;
import tn.esprit.autoloc.domain.Contrat;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Contrat")
public class ContratRestController {
    private final IContratServices contratServices;

    @PostMapping("/ajouterContrat")
    Contrat ajouterContrat(@RequestBody Contrat contrat) {
        return contratServices.create(contrat);
    }

    @GetMapping("/afficherContrat/{idContrat}")
    Contrat afficherContrat(@PathVariable("idContrat") Long id) {
        return contratServices.getContrat(id);
    }

    @GetMapping("/afficherListContrat")
    List<Contrat> afficherListContrat() {
        return contratServices.getContrats();
    }

    @PutMapping("/modifierContrat/{idContrat}")
    Contrat modifierContrat(@RequestBody Contrat contrat, @PathVariable("idContrat") Long id) {
        return contratServices.updateContrat(contrat, id);
    }

    @DeleteMapping("/supprimerContrat/{idContrat}")
    void supprimerContrat(@PathVariable("idContrat") Long id) {
        contratServices.deleteContrat(id);
    }
}
