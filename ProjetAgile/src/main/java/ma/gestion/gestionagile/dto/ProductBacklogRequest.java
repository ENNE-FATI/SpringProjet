package ma.gestion.gestionagile.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductBacklogRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom
) {}