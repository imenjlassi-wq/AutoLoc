
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientDTO;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final IClientService clientService;

    @Operation(summary = "Lister les clients")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping
    public List<ClientDTO> findAll() {
        return clientService.findAll();
    }

    @Operation(summary = "Consulter un client")
    @ApiResponse(responseCode = "200", description = "Client trouvé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @GetMapping("/{id}")
    public ClientDTO findById(
            @Parameter(description = "Identifiant")
            @PathVariable Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Créer un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientDTO create(@Valid @RequestBody ClientDTO dto) {
        return clientService.create(dto);
    }

    @Operation(summary = "Modifier un client")
    @ApiResponse(responseCode = "200", description = "Client modifié")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public ClientDTO update(
            @Parameter(description = "Identifiant")
            @PathVariable Long id,
            @Valid @RequestBody ClientDTO dto) {
        return clientService.update(id, dto);
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponse(responseCode = "204", description = "Client supprimé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
    }

    // 1. Rechercher un client par email
    @Operation(summary = "Rechercher un client par email")
    @GetMapping("/search/email")
    public Optional<ClientDTO> findByEmail(
            @RequestParam String email) {
        return clientService.findByEmail(email);
    }

    // 2. Rechercher un client par numéro de permis
    @Operation(summary = "Rechercher un client par numéro de permis")
    @GetMapping("/search/permis")
    public Optional<ClientDTO> findByNumPermis(
            @RequestParam String numPermis) {
        return clientService.findByNumPermis(numPermis);
    }

    // 3. Rechercher des clients par nom
    @Operation(summary = "Rechercher des clients par nom")
    @GetMapping("/search/nom")
    public List<ClientDTO> findByNomContaining(
            @RequestParam String nom) {
        return clientService.findByNomContaining(nom);
    }

    // 4. Vérifier si un email existe
    @Operation(summary = "Vérifier l'existence d'un email")
    @GetMapping("/exists/email")
    public boolean existsByEmail(
            @RequestParam String email) {
        return clientService.existsByEmail(email);
    }

}
