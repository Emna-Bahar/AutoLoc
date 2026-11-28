package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IPaiementServices;
import tn.esprit.autoloc.domain.Paiement;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Paiement")
public class PaiementRestController {

    private final IPaiementServices paiementServices;

    @PostMapping("/ajouterPaiement")
    Paiement ajouterPaiement(@RequestBody Paiement paiement) {
        return paiementServices.create(paiement);
    }

    @GetMapping("/afficherPaiement/{idPaiement}")
    Paiement afficherPaiement(@PathVariable("idPaiement") Long id) {
        return paiementServices.getPaiement(id);
    }

    @GetMapping("/afficherListPaiement")
    List<Paiement> afficherListPaiement() {
        return paiementServices.getPaiements();
    }

    @PutMapping("/modifierPaiement/{idPaiement}")
    Paiement modifierPaiement(@RequestBody Paiement paiement, @PathVariable("idPaiement") Long id) {
        return paiementServices.updatePaiement(paiement, id);
    }

    @DeleteMapping("/supprimerPaiement/{idPaiement}")
    void supprimerPaiement(@PathVariable("idPaiement") Long id) {
        paiementServices.deletePaiement(id);
    }
}