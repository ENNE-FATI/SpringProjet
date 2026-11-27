package ma.gestion.gestionagile.mapper;

import ma.gestion.gestionagile.dto.EpicResponse;
import ma.gestion.gestionagile.dto.ProductBacklogResponse;
import ma.gestion.gestionagile.dto.UserStoryResponse;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.entity.UserStory;

public final class Mapper {

    private Mapper() {}

    public static ProductBacklogResponse toResponse(ProductBacklog b) {
        return new ProductBacklogResponse(b.getId(), b.getNom());
    }

    public static EpicResponse toResponse(Epic e) {
        return new EpicResponse(e.getId(), e.getTitre(), e.getDescription(),
                e.getProductBacklog().getId());
    }

    public static UserStoryResponse toResponse(UserStory s) {
        Epic e = s.getEpic();
        return new UserStoryResponse(
                s.getId(), s.getTitre(), s.getDescription(), s.getCriteresAcceptation(),
                s.getPriorite(), s.getStatut(),
                s.getProductBacklog().getId(),
                e == null ? null : e.getId(),
                e == null ? null : e.getTitre());
    }
}