
package tn.esprit.autoloc.web.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;
import tn.esprit.autoloc.web.dto.TopClientDTO;
import org.springframework.data.domain.PageRequest;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.enums.StatutReservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.validator.ReservationRequestValidator;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Reservations", description = "Gestion des réservations")
public class ReservationController {

    private final IReservationService reservationService;
    private final ReservationRequestValidator reservationRequestValidator;

    @Operation(summary = "Lister les réservations")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<ReservationResponseDTO> findAll() {
        return reservationService.findAll();
    }

    @Operation(summary = "Consulter une réservation")
    @ApiResponse(responseCode = "200", description = "Réservation trouvée")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @GetMapping("/{id}")
    public ReservationResponseDTO findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @Operation(summary = "Créer une réservation")
    @ApiResponse(responseCode = "201", description = "Réservation créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    public ResponseEntity<Object> create(
            @Valid @RequestBody ReservationRequestDTO dto,
            BindingResult result) {

        reservationRequestValidator.validate(dto, result);

        if (result.hasErrors()) {
            return buildValidationResponse(result);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationService.create(dto));
    }

    @Operation(summary = "Modifier une réservation")
    @ApiResponse(responseCode = "200", description = "Réservation modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @PutMapping("/{id}")
    public ResponseEntity<Object> update(
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequestDTO dto,
            BindingResult result) {

        reservationRequestValidator.validate(dto, result);

        if (result.hasErrors()) {
            return buildValidationResponse(result);
        }

        return ResponseEntity.ok(reservationService.update(id, dto));
    }

    @Operation(summary = "Supprimer une réservation")
    @ApiResponse(responseCode = "204", description = "Réservation supprimée")
    @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }

    private ResponseEntity<Object> buildValidationResponse(BindingResult result) {

        Map<String, String> erreurs = new HashMap<>();

        result.getFieldErrors().forEach(err ->
                erreurs.put(err.getField(), err.getDefaultMessage())
        );

        return ResponseEntity.badRequest().body(erreurs);
    }

    // Exercice 3 — Recherche de réservations

    @GetMapping("/search/client/{idClient}")
    public List<ReservationResponseDTO> findByClientId(
            @PathVariable Long idClient) {
        return reservationService.findByClientId(idClient);
    }

    @GetMapping("/search/vehicule/{vehiculeId}/statut-exclu")
    public List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(
            @PathVariable Long vehiculeId,
            @RequestParam StatutReservation statut) {
        return reservationService.findByVehiculeIdAndStatutNot(vehiculeId, statut);
    }

    @GetMapping("/search/statut")
    public List<ReservationResponseDTO> findByStatut(
            @RequestParam StatutReservation statut) {
        return reservationService.findByStatut(statut);
    }

    @GetMapping("/search/periode")
    public List<ReservationResponseDTO> findByDateDebutBetween(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationService.findByDateDebutBetween(debut, fin);
    }

    @GetMapping("/search/date-fin")
    public List<ReservationResponseDTO> findByDateFinAfter(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinAfter(date);
    }

    @GetMapping("/search/agence")
    public List<ReservationResponseDTO> findByStatutAndAgenceId(
            @RequestParam StatutReservation statut,
            @RequestParam Long agenceId) {
        return reservationService.findByStatutAndAgenceId(statut, agenceId);
    }

    @GetMapping("/exists/vehicule")
    public boolean existsByVehiculeIdAndStatut(
            @RequestParam Long vehiculeId,
            @RequestParam StatutReservation statut) {
        return reservationService.existsByVehiculeIdAndStatut(vehiculeId, statut);
    }
    // Exercice 8.1 — Top 5 clients par nombre de réservations

    @GetMapping("/top-clients")
    public List<TopClientDTO> topClients(
            @RequestParam(defaultValue = "5") int limit) {
        return reservationService.topClients(PageRequest.of(0, limit));
    }

}
