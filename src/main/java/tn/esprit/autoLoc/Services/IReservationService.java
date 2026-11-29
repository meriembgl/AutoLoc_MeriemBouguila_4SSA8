package tn.esprit.autoLoc.Services;

import tn.esprit.autoLoc.entities.Reservation;
import java.util.List;
import java.time.LocalDate;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    Reservation recupererReservationParId(Long id);
    List<Reservation> recupererToutesLesReservations();
    void supprimerReservation(Long id);
    void affecterClientAReservation(Long idClient, Long idReservation);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
    List<Reservation> rechercherReservationsDebutApres(LocalDate date);
    List<Reservation> rechercherReservationsFinAvant(LocalDate date);
}
