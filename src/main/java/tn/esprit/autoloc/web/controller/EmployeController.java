
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.enums.RoleEmploye;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;

import java.util.List;

@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
@Tag(name = "Employes", description = "Gestion des employés")
public class EmployeController {

    private final IEmployeService employeService;

    @Operation(summary = "Lister les employés")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<EmployeDTO> findAll() {
        return employeService.findAll();
    }

    @Operation(summary = "Consulter un employé")
    @ApiResponse(responseCode = "200", description = "Employé trouvé")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @GetMapping("/{id}")
    public EmployeDTO findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        return employeService.findById(id);
    }

    @Operation(summary = "Créer un employé")
    @ApiResponse(responseCode = "201", description = "Employé créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDTO create(
            @Valid @RequestBody EmployeDTO employeDTO) {
        return employeService.create(employeDTO);
    }

    @Operation(summary = "Modifier un employé")
    @ApiResponse(responseCode = "200", description = "Employé modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @PutMapping("/{id}")
    public EmployeDTO update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeDTO employeDTO) {
        return employeService.update(id, employeDTO);
    }

    @Operation(summary = "Supprimer un employé")
    @ApiResponse(responseCode = "204", description = "Employé supprimé")
    @ApiResponse(responseCode = "404", description = "Employé introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        employeService.deleteById(id);
    }

    @Operation(summary = "Affecter un employé à une agence")
    @PutMapping("/{employeId}/agence/{agenceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void affecterEmployeAAgence(
            @PathVariable Long employeId,
            @PathVariable Long agenceId) {
        employeService.affecterEmployeAAgence(employeId, agenceId);
    }

    @Operation(summary = "Désaffecter un employé de son agence")
    @PutMapping("/{employeId}/desaffecter-agence")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desaffecterEmployeDeAgence(
            @PathVariable Long employeId) {
        employeService.desaffecterEmployeDeAgence(employeId);
    }

    // Recherche des employés par nom d'agence
    @GetMapping("/search/agence")
    public List<EmployeDTO> findByAgenceNom(@RequestParam String nomAgence) {
        return employeService.findByAgenceNom(nomAgence);
    }

    // Recherche des employés par agence et rôle
    @GetMapping("/search/agence-role")
    public List<EmployeDTO> findByAgenceIdAndRole(
            @RequestParam Long agenceId,
            @RequestParam RoleEmploye role) {
        return employeService.findByAgenceIdAndRole(agenceId, role);
    }

    // Recherche des employés par nom
    @GetMapping("/search/nom")
    public List<EmployeDTO> findByNomContaining(@RequestParam String nom) {
        return employeService.findByNomContaining(nom);
    }
}
