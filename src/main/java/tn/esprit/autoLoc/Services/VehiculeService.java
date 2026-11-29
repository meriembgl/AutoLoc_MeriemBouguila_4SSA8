package tn.esprit.autoLoc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoLoc.Repositories.AgenceRepositorie;
import tn.esprit.autoLoc.Repositories.EquipementRepositorie;
import tn.esprit.autoLoc.Repositories.VehiculeRepositorie;
import tn.esprit.autoLoc.entities.Agence;
import tn.esprit.autoLoc.entities.Equipement;
import tn.esprit.autoLoc.entities.Vehicule;
import tn.esprit.autoLoc.entities.enums.CategorieVehicule;
import tn.esprit.autoLoc.entities.enums.StatutVehicule;

import java.util.List;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeService implements IVehiculeService {

    private final VehiculeRepositorie vehiculeRepo;
    private final AgenceRepositorie agenceRepo;
    private final EquipementRepositorie equipementRepo;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        if (vehicule.getIdVehicule() == null ||
                !vehiculeRepo.existsById(vehicule.getIdVehicule())) {
            throw new RuntimeException("Véhicule introuvable");
        }
        return vehiculeRepo.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public Vehicule recupererVehiculeParId(Long id) {
        return vehiculeRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> recupererTousLesVehicules() {
        return vehiculeRepo.findAll();
    }

    @Override
    public void supprimerVehicule(Long id) {
        if (!vehiculeRepo.existsById(id)) {
            throw new RuntimeException("Véhicule introuvable : " + id);
        }
        vehiculeRepo.deleteById(id);
    }

    @Override
    public void affecterVehiculeAAgence(Long idVehicule, Long idAgence) {
        Agence agence = agenceRepo.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));
        Vehicule vehicule = vehiculeRepo.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable : " + idVehicule));
        vehicule.setAgence(agence);
        vehiculeRepo.save(vehicule);
    }

    @Override
    public void desaffecterVehiculeDAgence(Long idVehicule) {
        Vehicule vehicule = recupererVehiculeParId(idVehicule);
        vehicule.setAgence(null);
        vehiculeRepo.save(vehicule);
    }

    @Override
    public void affecterEquipementAVehicule(Long idEquipement, Long idVehicule) {
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable : " + idEquipement));
        Vehicule vehicule = recupererVehiculeParId(idVehicule);
        vehicule.getEquipements().add(equipement);
        vehiculeRepo.save(vehicule);
    }

    @Override
    public void desaffecterEquipementDeVehicule(Long idEquipement, Long idVehicule) {
        Equipement equipement = equipementRepo.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable : " + idEquipement));
        Vehicule vehicule = recupererVehiculeParId(idVehicule);
        vehicule.getEquipements().remove(equipement);
        vehiculeRepo.save(vehicule);
    }

    @Override
    public List<Vehicule> recupereVehiculeParMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    @Override
    public List<Vehicule> recupereVehiculeParCategorie(CategorieVehicule categorie) {
        return vehiculeRepo.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> recupereVehiculeParStatut(StatutVehicule statut) {
        return vehiculeRepo.findByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepo.getVehiculesByAgence(idAgence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepo.countVehiculesByAgence();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesParMarqueContenant(String marque) {
        return vehiculeRepo.findByMarqueContaining(marque);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesParModeleCommencantPar(String modele) {
        return vehiculeRepo.findByModeleStartingWith(modele);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesTarifSuperieurA100() {
        return vehiculeRepo.findByTarifJournalierGreaterThan(new BigDecimal("100"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesTarifInferieurA50() {
        return vehiculeRepo.findByTarifJournalierLessThan(new BigDecimal("50"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesTarifSuperieurOuEgalA80() {
        return vehiculeRepo.findByTarifJournalierGreaterThanEqual(new BigDecimal("80"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesDisponiblesParMarque(String marque) {
        return vehiculeRepo.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesSUVouBerline() {
        return vehiculeRepo.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> rechercherVehiculesParMarqueTarifInferieurA100(String marque) {
        return vehiculeRepo.findByMarqueAndTarifJournalierLessThan(marque, new BigDecimal("100"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> recupererVehiculesDisponiblesParTarifCroissant() {
        return vehiculeRepo.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicule> recupererVehiculesParTarifDecroissant() {
        return vehiculeRepo.findAllByOrderByTarifJournalierDesc();
    }
}
