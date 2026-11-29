package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Agence;
import tn.esprit.autoLoc.Services.AgenceService;

import java.util.List;

@RestController
@RequestMapping("/Agence")
@AllArgsConstructor
public class AgenceController {

    private AgenceService agenceService;

    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @DeleteMapping("/supprimerAgence/{id}")
    public void supprimerAgence(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }

    @GetMapping("/recupererAgence")
    public List<Agence> recupererAgence() {
        return agenceService.recupereAgence();
    }

    @GetMapping("/recupererAgencesParVille/{ville}")
    public List<Agence> recupererAgencesParVille(@PathVariable String ville) {
        return agenceService.recupereAgenceParVille(ville);
    }

    @GetMapping("/nomSeTerminePar/{suffixe}")
    public List<Agence> rechercherParNomSeTerminantPar(@PathVariable String suffixe) {
        return agenceService.rechercherAgencesParNomSeTerminantPar(suffixe);
    }

    @PutMapping("/modifierAgence")
    public Agence modifierAgence(
            @RequestBody Agence agence) {
        return agenceService.modifAgence(agence);
    }

}
