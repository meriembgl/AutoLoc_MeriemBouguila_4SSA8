
package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Paiement;
import tn.esprit.autoLoc.Services.PaiementService;

import java.util.List;

@RestController
@RequestMapping("/Paiement")
@AllArgsConstructor
public class PaiementController {

    private PaiementService paiementService;

    @PostMapping("/ajouterPaiement")
    public Paiement ajouterPaiement(@RequestBody Paiement paiement) {
        return paiementService.ajouterPaiement(paiement);
    }

    @DeleteMapping("/supprimerPaiement/{id}")
    public void supprimerPaiement(@PathVariable Long id) {
        paiementService.supprimerPaiement(id);
    }

    @GetMapping("/recupererPaiements")
    public List<Paiement> recupererPaiements() {
        return paiementService.recupererTousLesPaiements();
    }

    @GetMapping("/recupererPaiement/{id}")
    public Paiement recupererPaiementParId(@PathVariable Long id) {
        return paiementService.recupererPaiementParId(id);
    }

    @PutMapping("/modifierPaiement")
    public Paiement modifierPaiement(@RequestBody Paiement paiement) {
        return paiementService.modifierPaiement(paiement);
    }

    @PutMapping("/affecterPaiementAContrat/{idPaiement}/{idContrat}")
    public void affecterPaiementAContrat(
            @PathVariable Long idPaiement,
            @PathVariable Long idContrat) {
        paiementService.affecterPaiementAContrat(idPaiement, idContrat);
    }
}
