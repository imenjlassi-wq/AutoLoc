package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;
import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence,Long> {
    List<Agence> findByVille(String ville);
    List<Agence> findByNomContaining(String nom);
    List<Agence> findByVilleContaining(String ville);
}
