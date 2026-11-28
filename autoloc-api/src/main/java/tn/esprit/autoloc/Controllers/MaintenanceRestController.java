package tn.esprit.autoloc.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Services.IMaintenanceServices;
import tn.esprit.autoloc.domain.Maintenance;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Maintenance")
public class MaintenanceRestController {

    private final IMaintenanceServices maintenanceServices;

    @PostMapping("/ajouterMaintenance")
    Maintenance ajouterMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceServices.create(maintenance);
    }

    @GetMapping("/afficherMaintenance/{idMaintenance}")
    Maintenance afficherMaintenance(@PathVariable("idMaintenance") Long id) {
        return maintenanceServices.getMaintenance(id);
    }

    @GetMapping("/afficherListMaintenance")
    List<Maintenance> afficherListMaintenance() {
        return maintenanceServices.getMaintenances();
    }

    @PutMapping("/modifierMaintenance/{idMaintenance}")
    Maintenance modifierMaintenance(@RequestBody Maintenance maintenance, @PathVariable("idMaintenance") Long id) {
        return maintenanceServices.updateMaintenance(maintenance, id);
    }

    @DeleteMapping("/supprimerMaintenance/{idMaintenance}")
    void supprimerMaintenance(@PathVariable("idMaintenance") Long id) {
        maintenanceServices.deleteMaintenance(id);
    }
}