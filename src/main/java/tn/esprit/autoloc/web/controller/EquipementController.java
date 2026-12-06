
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
@Tag(name = "Equipements", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService equipementService;

    @Operation(summary = "Lister les équipements")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<EquipementDTO> findAll() {
        return equipementService.findAll();
    }

    @Operation(summary = "Consulter un équipement")
    @ApiResponse(responseCode = "200", description = "Equipement trouvé")
    @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    @GetMapping("/{id}")
    public EquipementDTO findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {

        return equipementService.findById(id);
    }

    @Operation(summary = "Créer un équipement")
    @ApiResponse(responseCode = "201", description = "Equipement créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDTO create(@RequestBody EquipementDTO dto) {
        return equipementService.create(dto);
    }

    @Operation(summary = "Modifier un équipement")
    @ApiResponse(responseCode = "200", description = "Equipement modifié")
    @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public EquipementDTO update(
            @Parameter(description = "Identifiant")
            @PathVariable Long id,
            @RequestBody EquipementDTO dto) {

        return equipementService.update(id, dto);
    }

    @Operation(summary = "Supprimer un équipement")
    @ApiResponse(responseCode = "204", description = "Equipement supprimé")
    @ApiResponse(responseCode = "404", description = "Equipement introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {

        equipementService.deleteById(id);
    }
}
