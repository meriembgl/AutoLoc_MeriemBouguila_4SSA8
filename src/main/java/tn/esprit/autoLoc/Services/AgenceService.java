package tn.esprit.autoLoc.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoLoc.Repositories.AgenceRepositorie;
import tn.esprit.autoLoc.entities.Agence;

import java.util.List;
@Service
@AllArgsConstructor
@Transactional
public class AgenceService implements IAgenceService {
    private final AgenceRepositorie agenceRepo;
    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepo.save(agence);
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepo.deleteById(id);
    }

    @Override
    public List<Agence> recupereAgence() {
        List<Agence> agences = agenceRepo.findAll();
        return agences;
    }

    @Override
    public Agence modifAgence(Agence agence) {

        return null;
    }

    @Override
    public List<Agence> recupereAgenceParVille(String Ville) {
        List<Agence> agences = agenceRepo.findByVille(Ville);
        return agences;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> rechercherAgencesParNomSeTerminantPar(String suffixe) {
        return agenceRepo.findByNomEndingWith(suffixe);
    }
}
