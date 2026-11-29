package tn.esprit.autoLoc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoLoc.entities.Reservation;

import java.util.List;
import java.time.LocalDate;

@Repository
public interface ReservationRepositorie extends JpaRepository <Reservation, Long> {
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) " +
            "FROM Client c LEFT JOIN c.reservations r " +
            "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();

    List<Reservation> findByDateDebutAfter(LocalDate date);

    List<Reservation> findByDateFinBefore(LocalDate date);
}
