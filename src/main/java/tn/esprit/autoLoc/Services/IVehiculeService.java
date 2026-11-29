package tn.esprit.autoLoc.Services;

import tn.esprit.autoLoc.entities.Vehicule;
import tn.esprit.autoLoc.entities.enums.CategorieVehicule;
import tn.esprit.autoLoc.entities.enums.StatutVehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule recupererVehiculeParId(Long id);
    List<Vehicule> recupererTousLesVehicules();
    void supprimerVehicule(Long id);
    void affecterVehiculeAAgence(Long idVehicule, Long idAgence);
    void desaffecterVehiculeDAgence(Long idVehicule);
    void affecterEquipementAVehicule(Long idEquipement, Long idVehicule);
    void desaffecterEquipementDeVehicule(Long idEquipement, Long idVehicule);
    List<Vehicule> recupereVehiculeParMarque(String marque);
    List<Vehicule> recupereVehiculeParCategorie(CategorieVehicule categorie);
    List<Vehicule> recupereVehiculeParStatut(StatutVehicule statut);
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();
    List<Vehicule> rechercherVehiculesParMarqueContenant(String marque);
    List<Vehicule> rechercherVehiculesParModeleCommencantPar(String modele);
    List<Vehicule> rechercherVehiculesTarifSuperieurA100();
    List<Vehicule> rechercherVehiculesTarifInferieurA50();
    List<Vehicule> rechercherVehiculesTarifSuperieurOuEgalA80();
    List<Vehicule> rechercherVehiculesDisponiblesParMarque(String marque);
    List<Vehicule> rechercherVehiculesSUVouBerline();
    List<Vehicule> rechercherVehiculesParMarqueTarifInferieurA100(String marque);
    List<Vehicule> recupererVehiculesDisponiblesParTarifCroissant();
    List<Vehicule> recupererVehiculesParTarifDecroissant();
}
