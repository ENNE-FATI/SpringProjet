package ma.gestion.gestionagile.service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestionagile.dto.UserStoryDto;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.UserStory;
import ma.gestion.gestionagile.enums.Moscow;
import ma.gestion.gestionagile.enums.StatutUserStory;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.EpicRepository;
import ma.gestion.gestionagile.repository.UserStoryRepository;

@Service
@RequiredArgsConstructor
public class UserStoryService {

    private final UserStoryRepository userStoryRepository;
    private final EpicRepository epicRepository;
    private final Mapper mapper;

    // Règles métier : Epic par défaut si aucun Epic choisi, statut TO_DO par défaut
    @Transactional
    public UserStoryDto creer(UserStoryDto dto) {
        Epic epic = trouverEpic(dto);
        UserStory story = mapper.toUserStory(dto, epic);
        story.setStatut(Objects.requireNonNullElse(dto.getStatut(), StatutUserStory.TO_DO));
        return mapper.toUserStoryDto(userStoryRepository.save(story));
    }

    @Transactional(readOnly = true)
    public List<UserStoryDto> lister(Long productBacklogId, Moscow priorite) {
        List<UserStory> stories = priorite == null
                ? userStoryRepository.findByEpicProductBacklogId(productBacklogId)
                : userStoryRepository.findByEpicProductBacklogIdAndPriorite(productBacklogId, priorite);

        return stories.stream().map(mapper::toUserStoryDto).toList();
    }

    @Transactional(readOnly = true)
    public List<UserStoryDto> listerParEpic(Long epicId) {
        return userStoryRepository.findByEpicId(epicId).stream()
                .map(mapper::toUserStoryDto)
                .toList();
    }

    @Transactional
    public UserStoryDto modifier(Long id, UserStoryDto dto) {
        UserStory story = userStoryRepository.findById(id).orElseThrow();
        story.setTitre(dto.getTitre());
        story.setDescription(dto.getDescription());
        story.setCriteresAcceptation(dto.getCriteresAcceptation());
        story.setStoryPoints(dto.getStoryPoints());
        story.setPriorite(dto.getPriorite());

        if (dto.getEpicId() != null) {
            story.setEpic(epicRepository.findById(dto.getEpicId()).orElseThrow());
        }
        return mapper.toUserStoryDto(userStoryRepository.save(story));
    }

    @Transactional
    public UserStoryDto changerStatut(Long id, StatutUserStory statut) {
        UserStory story = userStoryRepository.findById(id).orElseThrow();
        story.setStatut(statut);
        return mapper.toUserStoryDto(userStoryRepository.save(story));
    }

    @Transactional
    public void supprimer(Long id) {
        userStoryRepository.deleteById(id);
    }

    private Epic trouverEpic(UserStoryDto dto) {
        return dto.getEpicId() != null
                ? epicRepository.findById(dto.getEpicId()).orElseThrow()
                : epicRepository.findByProductBacklogIdAndParDefautTrue(dto.getProductBacklogId()).orElseThrow();
    }
}