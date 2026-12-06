package tn.esprit.autoloc.web.dto;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeDTO {

    private Long id;

    @NotBlank(message = "Le nom de l'employé est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom de l'employé est obligatoire")
    private String prenom;

    @NotBlank(message = "Le rôle de l'employé est obligatoire")
    private String role;

    private Long agenceId;
}