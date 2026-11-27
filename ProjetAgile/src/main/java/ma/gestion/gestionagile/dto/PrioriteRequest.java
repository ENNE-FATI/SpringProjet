package ma.gestion.gestionagile.dto;

import jakarta.validation.constraints.NotNull;
import ma.gestion.gestionagile.enums.Priorite;

public record PrioriteRequest(
        @NotNull(message = "La priorité est obligatoire") Priorite priorite
) {}