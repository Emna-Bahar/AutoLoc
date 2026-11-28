package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IEmployeServices;
import tn.esprit.autoloc.domain.Employe;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Employe")
public class EmployeRestController {

    private final IEmployeServices employeServices;

    @PostMapping("/ajouterEmploye")
    Employe ajouterEmploye(@RequestBody Employe employe) {
        return employeServices.create(employe);
    }

    @GetMapping("/afficherEmploye/{idEmploye}")
    Employe afficherEmploye(@PathVariable("idEmploye") Long id) {
        return employeServices.getEmploye(id);
    }

    @GetMapping("/afficherListEmploye")
    List<Employe> afficherListEmploye() {
        return employeServices.getEmployes();
    }

    @PutMapping("/modifierEmploye/{idEmploye}")
    Employe modifierEmploye(@RequestBody Employe employe, @PathVariable("idEmploye") Long id) {
        return employeServices.updateEmploye(employe, id);
    }

    @DeleteMapping("/supprimerEmploye/{idEmploye}")
    void supprimerEmploye(@PathVariable("idEmploye") Long id) {
        employeServices.deleteEmploye(id);
    }
}