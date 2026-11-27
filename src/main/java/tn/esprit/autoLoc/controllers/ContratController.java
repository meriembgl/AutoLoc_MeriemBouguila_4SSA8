
package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Contrat;
import tn.esprit.autoLoc.Services.ContratService;

import java.util.List;

@RestController
@RequestMapping("/Contrat")
@AllArgsConstructor
public class ContratController {

    private ContratService contratService;

    @PostMapping("/ajouterContrat")
    public Contrat ajouterContrat(@RequestBody Contrat contrat) {
        return contratService.ajouterContrat(contrat);
    }

    @DeleteMapping("/supprimerContrat/{id}")
    public void supprimerContrat(@PathVariable Long id) {
        contratService.supprimerContrat(id);
    }

    @GetMapping("/recupererContrats")
    public List<Contrat> recupererContrats() {
        return contratService.recupererTousLesContrats();
    }

    @GetMapping("/recupererContrat/{id}")
    public Contrat recupererContratParId(@PathVariable Long id) {
        return contratService.recupererContratParId(id);
    }

    @PutMapping("/modifierContrat")
    public Contrat modifierContrat(@RequestBody Contrat contrat) {
        return contratService.modifierContrat(contrat);
    }

    @PutMapping("/affecterContratAReservation/{idContrat}/{idReservation}")
    public void affecterContratAReservation(
            @PathVariable Long idContrat,
            @PathVariable Long idReservation) {
        contratService.affecterContratAReservation(idContrat, idReservation);
    }

    @PutMapping("/desaffecterContratDeReservation/{idReservation}")
    public void desaffecterContratDeReservation(@PathVariable Long idReservation) {
        contratService.desaffecterContratDeReservation(idReservation);
    }
}
