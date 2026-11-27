package ma.gestion.gestionagile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ma.gestion.gestionagile.enums.Priorite;
import ma.gestion.gestionagile.enums.StatutUserStory;

public record UserStoryRequest(
        @NotBlank(message = "Le titre est obligatoire") String titre,
        String description,
        String criteresAcceptation,
        @NotNull(message = "La priorité est obligatoire") Priorite priorite,
        StatutUserStory statut,
        @NotNull(message = "productBacklogId est obligatoire") Long productBacklogId,
        Long epicId
) {}