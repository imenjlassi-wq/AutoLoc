
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.web.dto.ChiffreAffaireAgenceDTO;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(
        name = "Contrats",
        description = "Gestion des contrats de location"
)
public class ContratController {

    private final IContratService contratService;

    // 1. Lister tous les contrats
    @Operation(summary = "Lister tous les contrats")
    @ApiResponse(
            responseCode = "200",
            description = "Liste des contrats récupérée avec succès"
    )
    @GetMapping
    public List<ContratDTO> findAll() {
        return contratService.findAll();
    }

    // 2. Consulter un contrat par son ID
    @Operation(summary = "Consulter un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat trouvé")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @GetMapping("/{id}")
    public ContratDTO findById(
            @Parameter(description = "Identifiant du contrat")
            @PathVariable Long id
    ) {
        return contratService.findById(id);
    }

    // 3. Créer un contrat
    @Operation(summary = "Créer un contrat")
    @ApiResponse(
            responseCode = "201",
            description = "Contrat créé avec succès"
    )
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDTO create(@Valid @RequestBody ContratDTO dto) {
        return contratService.create(dto);
    }

    // 4. Modifier un contrat
    @Operation(summary = "Modifier un contrat")
    @ApiResponse(responseCode = "200", description = "Contrat modifié avec succès")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public ContratDTO update(
            @Parameter(description = "Identifiant du contrat")
            @PathVariable Long id,
            @Valid @RequestBody ContratDTO dto
    ) {
        return contratService.update(id, dto);
    }

    // 5. Supprimer un contrat
    @Operation(summary = "Supprimer un contrat")
    @ApiResponse(responseCode = "204", description = "Contrat supprimé avec succès")
    @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant du contrat")
            @PathVariable Long id
    ) {
        contratService.deleteById(id);
    }
    // Exercice 9.1 — Chiffre d'affaires par agence
    @Operation(summary = "Calculer le chiffre d'affaires par agence")
    @ApiResponse(responseCode = "200", description = "Chiffre d'affaires calculé")
    @GetMapping("/chiffre-affaires/agences")
    public List<ChiffreAffaireAgenceDTO> calculerChiffreAffaireParAgence() {
        return contratService.calculerChiffreAffaireParAgence();
    }
    @GetMapping("/echeance-proche")
    public List<Contrat> trouverContratsAEcheanceProche(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate aujourdhui,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateLimite) {

        return contratService.trouverContratsAEcheanceProche(
                aujourdhui, dateLimite);
    }

}
