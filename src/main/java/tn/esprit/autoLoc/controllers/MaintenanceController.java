
package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Maintenance;
import tn.esprit.autoLoc.Services.MaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/Maintenance")
@AllArgsConstructor
public class MaintenanceController {

    private MaintenanceService maintenanceService;

    @PostMapping("/ajouterMaintenance")
    public Maintenance ajouterMaintenance(
            @RequestBody Maintenance maintenance) {
        return maintenanceService.ajouterMaintenance(maintenance);
    }

    @DeleteMapping("/supprimerMaintenance/{id}")
    public void supprimerMaintenance(@PathVariable Long id) {
        maintenanceService.supprimerMaintenance(id);
    }

    @GetMapping("/recupererMaintenances")
    public List<Maintenance> recupererMaintenances() {
        return maintenanceService.recupererToutesLesMaintenances();
    }

    @GetMapping("/recupererMaintenance/{id}")
    public Maintenance recupererMaintenanceParId(@PathVariable Long id) {
        return maintenanceService.recupererMaintenanceParId(id);
    }

    @PutMapping("/modifierMaintenance")
    public Maintenance modifierMaintenance(
            @RequestBody Maintenance maintenance) {
        return maintenanceService.modifierMaintenance(maintenance);
    }

}
