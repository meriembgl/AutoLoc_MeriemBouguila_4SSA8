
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

    @GetMapping("/marqueContient/{marque}")
    public List<Vehicule> rechercherParMarqueContenant(@PathVariable String marque) {
        return vehiculeService.rechercherVehiculesParMarqueContenant(marque);
    }

    @GetMapping("/modeleCommencePar/{modele}")
    public List<Vehicule> rechercherParModeleCommencantPar(@PathVariable String modele) {
        return vehiculeService.rechercherVehiculesParModeleCommencantPar(modele);
    }

    @GetMapping("/tarifSuperieurA100")
    public List<Vehicule> rechercherTarifSuperieurA100() {
        return vehiculeService.rechercherVehiculesTarifSuperieurA100();
    }

    @GetMapping("/tarifInferieurA50")
    public List<Vehicule> rechercherTarifInferieurA50() {
        return vehiculeService.rechercherVehiculesTarifInferieurA50();
    }

    @GetMapping("/tarifSuperieurOuEgalA80")
    public List<Vehicule> rechercherTarifSuperieurOuEgalA80() {
        return vehiculeService.rechercherVehiculesTarifSuperieurOuEgalA80();
    }

    @GetMapping("/disponiblesParMarque/{marque}")
    public List<Vehicule> rechercherDisponiblesParMarque(@PathVariable String marque) {
        return vehiculeService.rechercherVehiculesDisponiblesParMarque(marque);
    }

    @GetMapping("/categorieSUVouBerline")
    public List<Vehicule> rechercherSUVouBerline() {
        return vehiculeService.rechercherVehiculesSUVouBerline();
    }

    @GetMapping("/marque/{marque}/tarifInferieurA100")
    public List<Vehicule> rechercherParMarqueEtTarifInferieurA100(@PathVariable String marque) {
        return vehiculeService.rechercherVehiculesParMarqueTarifInferieurA100(marque);
    }

    @GetMapping("/disponiblesParTarifCroissant")
    public List<Vehicule> recupererDisponiblesParTarifCroissant() {
        return vehiculeService.recupererVehiculesDisponiblesParTarifCroissant();
    }

    @GetMapping("/parTarifDecroissant")
    public List<Vehicule> recupererParTarifDecroissant() {
        return vehiculeService.recupererVehiculesParTarifDecroissant();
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
