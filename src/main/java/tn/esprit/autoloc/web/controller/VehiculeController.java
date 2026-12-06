
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import tn.esprit.autoloc.domain.enums.StatutVehicule;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import java.math.BigDecimal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDTO findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.create(dto);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public VehiculeDTO update(
            @Parameter(description = "Identifiant")
            @PathVariable Long id,
            @Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.update(id, dto);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponse(responseCode = "200", description = "Véhicule affecté avec succès")
    @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    @PutMapping("/{vehiculeId}/agence/{agenceId}")
    public void affecterVehiculeAAgence(
            @PathVariable Long vehiculeId,
            @PathVariable Long agenceId) {
        vehiculeService.affecterVehiculeAAgence(vehiculeId, agenceId);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @ApiResponse(responseCode = "200", description = "Véhicule désaffecté avec succès")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @ApiResponse(responseCode = "400", description = "Véhicule déjà désaffecté")
    @PutMapping("/{vehiculeId}/desaffecter-agence")
    public void desaffecterVehiculeDeAgence(
            @PathVariable Long vehiculeId) {
        vehiculeService.desaffecterVehiculeDeAgence(vehiculeId);
    }

    // 1. Rechercher les véhicules par ville de l'agence
    @GetMapping("/search/ville")
    public List<VehiculeDTO> findByAgenceVille(
            @RequestParam String ville) {
        return vehiculeService.findByAgenceVille(ville);
    }

    // 2. Rechercher par statut et identifiant de l'agence
    @GetMapping("/search/statut-agence")
    public List<VehiculeDTO> findByStatutAndAgenceId(
            @RequestParam StatutVehicule statut,
            @RequestParam Long agenceId) {
        return vehiculeService.findByStatutAndAgenceId(statut, agenceId);
    }

    // 3. Rechercher par statut avec pagination
    @GetMapping("/search/statut-page")
    public Page<VehiculeDTO> findByStatut(
            @RequestParam StatutVehicule statut,
            @PageableDefault(size = 5) Pageable pageable) {
        return vehiculeService.findByStatut(statut, pageable);
    }

    // 4. Rechercher par ville et catégorie
    @GetMapping("/search/ville-categorie")
    public List<VehiculeDTO> findByAgenceVilleAndCategorie(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie) {
        return vehiculeService.findByAgenceVilleAndCategorie(ville, categorie);
    }

    // 5. Vérifier l'existence d'un véhicule selon son statut
    @GetMapping("/{vehiculeId}/exists")
    public boolean existsByIdVehiculeAndStatut(
            @PathVariable Long vehiculeId,
            @RequestParam StatutVehicule statut) {
        return vehiculeService.existsByIdVehiculeAndStatut(vehiculeId, statut);
    }

    // 6. Compter les véhicules par statut
    @GetMapping("/count")
    public long countByStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    // 7. Rechercher les véhicules avec un tarif inférieur
    @GetMapping("/search/tarif-inferieur")
    public List<VehiculeDTO> findByTarifJournalierLessThan(
            @RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierLessThan(tarif);
    }

    // 8. Rechercher les véhicules avec un tarif supérieur
    @GetMapping("/search/tarif-superieur")
    public List<VehiculeDTO> findByTarifJournalierGreaterThan(
            @RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifJournalierGreaterThan(tarif);
    }

    // 9. Trier les véhicules par tarif croissant
    @GetMapping("/sort/tarif-asc")
    public List<VehiculeDTO> findAllByOrderByTarifJournalierAsc() {
        return vehiculeService.findAllByOrderByTarifJournalierAsc();
    }

    @GetMapping("/disponibles")
    public List<VehiculeDTO> rechercherVehiculesDisponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateDebut,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateFin) {

        return vehiculeService.rechercherVehiculesDisponibles(
                ville, categorie, dateDebut, dateFin);
    }

    @GetMapping("/a-releaser")
    public List<VehiculeDTO> trouverVehiculesAReleaser(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return vehiculeService.trouverVehiculesAReleaser(date);
    }
}
