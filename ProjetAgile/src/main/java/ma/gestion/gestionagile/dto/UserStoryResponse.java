package ma.gestion.gestionagile.dto;

import ma.gestion.gestionagile.enums.Priorite;
import ma.gestion.gestionagile.enums.StatutUserStory;

public record UserStoryResponse(
        Long id,
        String titre,
        String description,
        String criteresAcceptation,
        Priorite priorite,
        StatutUserStory statut,
        Long productBacklogId,
        Long epicId,
        String epicTitre
) {}