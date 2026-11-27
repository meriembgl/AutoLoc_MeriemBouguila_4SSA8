package tn.esprit.autoLoc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoLoc.Repositories.ContratRepositorie;
import tn.esprit.autoLoc.Repositories.ReservationRepositorie;
import tn.esprit.autoLoc.entities.Contrat;
import tn.esprit.autoLoc.entities.Reservation;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratService implements IContratService {

    private final ContratRepositorie contratRepo;
    private final ReservationRepositorie reservationRepo;

    @Override
    public Contrat ajouterContrat(Contrat contrat) {
        return contratRepo.save(contrat);
    }

    @Override
    public Contrat modifierContrat(Contrat contrat) {
        if (contrat.getIdContrat() == null ||
                !contratRepo.existsById(contrat.getIdContrat())) {
            throw new RuntimeException("Contrat introuvable");
        }
        return contratRepo.save(contrat);
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat recupererContratParId(Long id) {
        return contratRepo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Contrat introuvable : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> recupererTousLesContrats() {
        return contratRepo.findAll();
    }

    @Override
    public void supprimerContrat(Long id) {
        if (!contratRepo.existsById(id)) {
            throw new RuntimeException("Contrat introuvable : " + id);
        }
        contratRepo.deleteById(id);
    }

    @Override
    public void affecterContratAReservation(Long idContrat, Long idReservation) {
        Contrat contrat = contratRepo.findById(idContrat)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable : " + idContrat));
        Reservation reservation = reservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable : " + idReservation));
        if (reservation.getContrat() != null
                && !reservation.getContrat().getIdContrat().equals(idContrat)) {
            throw new RuntimeException("La réservation est déjà associée à un autre contrat");
        }
        contrat.setReservation(reservation);
        reservation.setContrat(contrat);
        contratRepo.save(contrat);
    }

    @Override
    public void desaffecterContratDeReservation(Long idReservation) {
        Reservation reservation = reservationRepo.findById(idReservation)
                .orElseThrow(() -> new RuntimeException("Réservation introuvable : " + idReservation));
        Contrat contrat = reservation.getContrat();
        if (contrat != null) {
            contrat.setReservation(null);
            reservation.setContrat(null);
            contratRepo.save(contrat);
        }
    }
}
