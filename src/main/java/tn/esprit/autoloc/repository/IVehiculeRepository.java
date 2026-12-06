
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Recherche par ville de l'agence
    List<Vehicule> findByAgence_Ville(String ville);

    // 2. Recherche par statut et agence
    List<Vehicule> findByStatutAndAgence_Id(
            StatutVehicule statut, Long agenceId);

    // 3. Recherche par statut avec pagination
    Page<Vehicule> findByStatut(
            StatutVehicule statut, Pageable pageable);

    // 4. Recherche par ville et catégorie
    List<Vehicule> findByAgence_VilleAndCategorie(
            String ville, CategorieVehicule categorie);

    // 5. Vérifier l'existence par identifiant et statut
    boolean existsByIdVehiculeAndStatut(
            Long vehiculeId, StatutVehicule statut);

    // 6. Compter les véhicules par statut
    long countByStatut(StatutVehicule statut);

    // 7. Tarif inférieur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 8. Tarif supérieur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Trier par tarif croissant
    List<Vehicule> findAllByOrderByTarifJournalierAsc();

    @Query("""
    SELECT v
    FROM Vehicule v
    JOIN v.agence a
    WHERE a.ville = :ville
    AND v.categorie = :categorie
    AND v.statut = tn.esprit.autoloc.domain.enums.StatutVehicule.DISPONIBLE
    AND NOT EXISTS (
        SELECT r
        FROM Reservation r
        WHERE r.vehicule = v
        AND r.statut IN (
            tn.esprit.autoloc.domain.enums.StatutReservation.CONFIRMEE,
            tn.esprit.autoloc.domain.enums.StatutReservation.EN_ATTENTE
        )
        AND r.dateDebut <= :dateFin
        AND r.dateFin >= :dateDebut
    )
    """)
    List<Vehicule> rechercherVehiculesDisponibles(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicule categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );


    @Query("""
    SELECT DISTINCT v
    FROM Vehicule v
    JOIN v.reservations r
    WHERE r.dateFin <= :date
    AND r.statut = tn.esprit.autoloc.domain.enums.StatutReservation.CONFIRMEE
    AND v.statut = tn.esprit.autoloc.domain.enums.StatutVehicule.LOUE
    """)
    List<Vehicule> trouverVehiculesAReleaser(
            @Param("date") LocalDate date
    );
}
