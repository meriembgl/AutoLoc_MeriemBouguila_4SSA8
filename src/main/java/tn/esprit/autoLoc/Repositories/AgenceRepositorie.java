package tn.esprit.autoLoc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoLoc.entities.Agence;

import java.util.List;

@Repository
public interface AgenceRepositorie extends JpaRepository<Agence, Long> {
    List<Agence> findByVille(String ville);

    List<Agence> findByNomEndingWith(String suffixe);
}
