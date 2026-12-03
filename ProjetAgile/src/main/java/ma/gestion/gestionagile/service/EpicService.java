package ma.gestion.gestionagile.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestionagile.dto.EpicDto;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.entity.UserStory;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.EpicRepository;
import ma.gestion.gestionagile.repository.ProductBacklogRepository;
import ma.gestion.gestionagile.repository.UserStoryRepository;

@Service
@RequiredArgsConstructor
public class EpicService {

    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final UserStoryRepository userStoryRepository;
    private final Mapper mapper;

    @Transactional
    public EpicDto creer(EpicDto dto) {
        ProductBacklog backlog = productBacklogRepository.findById(dto.getProductBacklogId()).orElseThrow();
        return mapper.toEpicDto(epicRepository.save(mapper.toEpic(dto, backlog)));
    }

    @Transactional(readOnly = true)
    public List<EpicDto> lister(Long productBacklogId) {
        return epicRepository.findByProductBacklogId(productBacklogId).stream()
                .map(mapper::toEpicDto)
                .toList();
    }

    @Transactional
    public EpicDto modifier(Long id, EpicDto dto) {
        Epic epic = epicRepository.findById(id).orElseThrow();
        epic.setTitre(dto.getTitre());
        epic.setDescription(dto.getDescription());
        return mapper.toEpicDto(epicRepository.save(epic));
    }

    // Règles métier : l'Epic par défaut ne se supprime pas ;
    // les User Stories d'un Epic supprimé passent dans l'Epic par défaut.
    @Transactional
    public void supprimer(Long id) {
        epicRepository.findById(id)
                .filter(epic -> !epic.isParDefaut())
                .ifPresent(this::supprimerEtDeplacerStories);
    }

    private void supprimerEtDeplacerStories(Epic epic) {
        Epic epicParDefaut = epicRepository
                .findByProductBacklogIdAndParDefautTrue(epic.getProductBacklog().getId())
                .orElseThrow();

        List<UserStory> stories = userStoryRepository.findByEpicId(epic.getId());
        stories.forEach(story -> story.setEpic(epicParDefaut));
        userStoryRepository.saveAll(stories);

        epicRepository.delete(epic);
    }
}