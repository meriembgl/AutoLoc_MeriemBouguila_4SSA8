package tn.esprit.autoLoc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoLoc.Repositories.ContratRepositorie;
import tn.esprit.autoLoc.Repositories.PaiementRepositorie;
import tn.esprit.autoLoc.entities.Contrat;
import tn.esprit.autoLoc.entities.Paiement;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementService implements IPaiementService {

    private final PaiementRepositorie paiementRepo;
    private final ContratRepositorie contratRepo;

    @Override
    public Paiement ajouterPaiement(Paiement paiement) {
        return paiementRepo.save(paiement);
    }

    @Override
    public Paiement modifierPaiement(Paiement paiement) {
        if (paiement.getIdPaiement() == null ||
                !paiementRepo.existsById(paiement.getIdPaiement())) {
            throw new RuntimeException("Paiement introuvable");
        }
        return paiementRepo.save(paiement);
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement recupererPaiementParId(Long id) {
        return paiementRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Paiement introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> recupererTousLesPaiements() {
        return paiementRepo.findAll();
    }

    @Override
    public void supprimerPaiement(Long id) {
        if (!paiementRepo.existsById(id)) {
            throw new RuntimeException("Paiement introuvable : " + id);
        }
        paiementRepo.deleteById(id);
    }

    @Override
    public void affecterPaiementAContrat(Long idPaiement, Long idContrat) {
        Paiement paiement = paiementRepo.findById(idPaiement)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable : " + idPaiement));
        Contrat contrat = contratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable : " + idContrat));
        if (paiement.getContrat() != null) {
            paiement.getContrat().getPaiements().remove(paiement);
        }
        paiement.setContrat(contrat);
        if (!contrat.getPaiements().contains(paiement)) {
            contrat.getPaiements().add(paiement);
        }
        paiementRepo.save(paiement);
    }

}
