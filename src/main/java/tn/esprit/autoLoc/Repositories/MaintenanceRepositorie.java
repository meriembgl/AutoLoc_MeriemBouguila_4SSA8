package tn.esprit.autoLoc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoLoc.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MaintenanceRepositorie extends JpaRepository<Maintenance, Long> {
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
