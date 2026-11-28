
package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Vehicule;
import tn.esprit.autoLoc.entities.enums.CategorieVehicule;
import tn.esprit.autoLoc.entities.enums.StatutVehicule;
import tn.esprit.autoLoc.Services.VehiculeService;

import java.util.List;

@RestController
@RequestMapping("/Vehicule")
@AllArgsConstructor
public class VehiculeController {

    private VehiculeService vehiculeService;

    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @GetMapping("/recupererVehicules")
    public List<Vehicule> recupererVehicules() {
        return vehiculeService.recupererTousLesVehicules();
    }

    @GetMapping("/recupererVehicule/{id}")
    public Vehicule recupererVehiculeParId(@PathVariable Long id) {
        return vehiculeService.recupererVehiculeParId(id);
    }

    @GetMapping("/recupererVehiculesParMarque/{marque}")
    public List<Vehicule> recupererVehiculesParMarque(@PathVariable String marque) {
        return vehiculeService.recupereVehiculeParMarque(marque);
    }

    @GetMapping("/recupererVehiculesParCategorie/{categorie}")
    public List<Vehicule> recupererVehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.recupereVehiculeParCategorie(categorie);
    }

    @GetMapping("/recupererVehiculesParStatut/{statut}")
    public List<Vehicule> recupererVehiculesParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.recupereVehiculeParStatut(statut);
    }

    @GetMapping( "/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @PutMapping("/affecterVehiculeAAgence/{idVehicule}/{idAgence}")
    public void affecterVehiculeAAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        vehiculeService.affecterVehiculeAAgence(idVehicule, idAgence);
    }

    @PutMapping("/desaffecterVehiculeDAgence/{idVehicule}")
    public void desaffecterVehiculeDAgence(@PathVariable Long idVehicule) {
        vehiculeService.desaffecterVehiculeDAgence(idVehicule);
    }

    @PutMapping("/affecterEquipementAVehicule/{idEquipement}/{idVehicule}")
    public void affecterEquipementAVehicule(
            @PathVariable Long idEquipement,
            @PathVariable Long idVehicule) {
        vehiculeService.affecterEquipementAVehicule(idEquipement, idVehicule);
    }

    @PutMapping("/desaffecterEquipementDeVehicule/{idEquipement}/{idVehicule}")
    public void desaffecterEquipementDeVehicule(
            @PathVariable Long idEquipement,
            @PathVariable Long idVehicule) {
        vehiculeService.desaffecterEquipementDeVehicule(idEquipement, idVehicule);
    }

}
