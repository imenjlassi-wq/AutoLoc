
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.domain.enums.StatutVehicule;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public interface IVehiculeService {

    // CRUD
    VehiculeDTO create(VehiculeDTO dto);
    VehiculeDTO findById(Long id);
    List<VehiculeDTO> findAll();
    VehiculeDTO update(Long id, VehiculeDTO dto);
    void deleteById(Long id);

    // Affectation
    void affecterVehiculeAAgence(Long vehiculeId, Long agenceId);
    void desaffecterVehiculeDeAgence(Long vehiculeId);

    // Query Methods

    // 1. Recherche par ville de l'agence
    List<VehiculeDTO> findByAgenceVille(String ville);

    // 2. Recherche par statut et agence
    List<VehiculeDTO> findByStatutAndAgenceId(
            StatutVehicule statut, Long agenceId);

    // 3. Recherche par statut avec pagination
    Page<VehiculeDTO> findByStatut(
            StatutVehicule statut, Pageable pageable);

    // 4. Recherche par ville et catégorie
    List<VehiculeDTO> findByAgenceVilleAndCategorie(
            String ville, CategorieVehicule categorie);

    // 5. Vérifier l'existence par identifiant et statut
    boolean existsByIdVehiculeAndStatut(
            Long vehiculeId, StatutVehicule statut);

    // 6. Compter les véhicules par statut
    long countByStatut(StatutVehicule statut);

    // 7. Tarif inférieur
    List<VehiculeDTO> findByTarifJournalierLessThan(BigDecimal tarif);

    // 8. Tarif supérieur
    List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Trier par tarif croissant
    List<VehiculeDTO> findAllByOrderByTarifJournalierAsc();

    List<VehiculeDTO> rechercherVehiculesDisponibles(
            String ville,
            CategorieVehicule categorie,
            LocalDate dateDebut,
            LocalDate dateFin
    );

    List<VehiculeDTO> trouverVehiculesAReleaser(LocalDate date);
}
