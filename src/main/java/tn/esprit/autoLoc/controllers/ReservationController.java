
package tn.esprit.autoLoc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoLoc.entities.Reservation;
import tn.esprit.autoLoc.Services.ReservationService;

import java.util.List;
import java.time.LocalDate;

@RestController
@RequestMapping("/Reservation")
@AllArgsConstructor
public class ReservationController {

    private ReservationService reservationService;

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(
            @RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @DeleteMapping("/supprimerReservation/{id}")
    public void supprimerReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }

    @GetMapping("/recupererReservations")
    public List<Reservation> recupererReservations() {
        return reservationService.recupererToutesLesReservations();
    }

    @GetMapping("/recupererReservation/{id}")
    public Reservation recupererReservationParId(@PathVariable Long id) {
        return reservationService.recupererReservationParId(id);
    }

    @GetMapping("/getReservationsByClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/countReservationsByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    @GetMapping("/dateDebutApres/{date}")
    public List<Reservation> rechercherDebutApres(@PathVariable LocalDate date) {
        return reservationService.rechercherReservationsDebutApres(date);
    }

    @GetMapping("/dateFinAvant/{date}")
    public List<Reservation> rechercherFinAvant(@PathVariable LocalDate date) {
        return reservationService.rechercherReservationsFinAvant(date);
    }

    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(
            @RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @PutMapping("/affecterClientAReservation/{idClient}/{idReservation}")
    public void affecterClientAReservation(
            @PathVariable Long idClient,
            @PathVariable Long idReservation) {
        reservationService.affecterClientAReservation(idClient, idReservation);
    }
}
