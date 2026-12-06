package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ChiffreAffaireAgenceDTO;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("""
        SELECT new tn.esprit.autoloc.web.dto.ChiffreAffaireAgenceDTO(
            a.id,
            a.nom,
            SUM(c.montantTotal)
        )
        FROM Contrat c
        JOIN c.reservation r
        JOIN r.vehicule v
        JOIN v.agence a
        WHERE c.valide = true
        GROUP BY a.id, a.nom
        ORDER BY SUM(c.montantTotal) DESC
        """)
    List<ChiffreAffaireAgenceDTO> calculerChiffreAffaireParAgence();
    @Query("""
    SELECT c
    FROM Contrat c
    WHERE c.dateEcheance BETWEEN :aujourdhui AND :dateLimite
    ORDER BY c.dateEcheance ASC
    """)
    List<Contrat> trouverContratsAEcheanceProche(
            @Param("aujourdhui") LocalDate aujourdhui,
            @Param("dateLimite") LocalDate dateLimite
    );

}