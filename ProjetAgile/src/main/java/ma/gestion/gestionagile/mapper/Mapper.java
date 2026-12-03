package ma.gestion.gestionagile.mapper;

import org.springframework.stereotype.Component;

import ma.gestion.gestionagile.dto.EpicDto;
import ma.gestion.gestionagile.dto.ProductBacklogDto;
import ma.gestion.gestionagile.dto.UserStoryDto;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.entity.Projet;
import ma.gestion.gestionagile.entity.UserStory;

// Le mapper ne fait que convertir : aucune règle métier, aucun accès base.
@Component
public class Mapper {

    // ----- ProductBacklog -----
    public ProductBacklogDto toBacklogDto(ProductBacklog backlog) {
        return ProductBacklogDto.builder()
                .id(backlog.getId())
                .nom(backlog.getNom())
                .projetId(backlog.getProjet().getId())
                .build();
    }

    public ProductBacklog toBacklog(ProductBacklogDto dto, Projet projet) {
        return ProductBacklog.builder()
                .nom(dto.getNom())
                .projet(projet)
                .build();
    }

    // ----- Epic -----
    public EpicDto toEpicDto(Epic epic) {
        return EpicDto.builder()
                .id(epic.getId())
                .titre(epic.getTitre())
                .description(epic.getDescription())
                .parDefaut(epic.isParDefaut())
                .productBacklogId(epic.getProductBacklog().getId())
                .build();
    }

    public Epic toEpic(EpicDto dto, ProductBacklog backlog) {
        return Epic.builder()
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .parDefaut(false)
                .productBacklog(backlog)
                .build();
    }

    // ----- UserStory -----
    public UserStoryDto toUserStoryDto(UserStory us) {
        return UserStoryDto.builder()
                .id(us.getId())
                .titre(us.getTitre())
                .description(us.getDescription())
                .criteresAcceptation(us.getCriteresAcceptation())
                .storyPoints(us.getStoryPoints())
                .priorite(us.getPriorite())
                .statut(us.getStatut())
                .epicId(us.getEpic().getId())
                .productBacklogId(us.getEpic().getProductBacklog().getId())
                .build();
    }

    public UserStory toUserStory(UserStoryDto dto, Epic epic) {
        return UserStory.builder()
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .criteresAcceptation(dto.getCriteresAcceptation())
                .storyPoints(dto.getStoryPoints())
                .priorite(dto.getPriorite())
                .statut(dto.getStatut())
                .epic(epic)
                .build();
    }
}