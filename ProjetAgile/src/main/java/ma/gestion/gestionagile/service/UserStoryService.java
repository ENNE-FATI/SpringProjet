package ma.gestion.gestionagile.service;

import ma.gestion.gestionagile.dto.UserStoryRequest;
import ma.gestion.gestionagile.dto.UserStoryResponse;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.entity.UserStory;
import ma.gestion.gestionagile.enums.Priorite;
import ma.gestion.gestionagile.enums.StatutUserStory;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.UserStoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

@Service
public class UserStoryService {

    private final UserStoryRepository storyRepo;
    private final ProductBacklogService backlogService;
    private final EpicService epicService;

    public UserStoryService(UserStoryRepository storyRepo,
                            ProductBacklogService backlogService,
                            EpicService epicService) {
        this.storyRepo = storyRepo;
        this.backlogService = backlogService;
        this.epicService = epicService;
    }

    @Transactional
    public UserStoryResponse create(UserStoryRequest req) {
        ProductBacklog backlog = backlogService.getEntity(req.productBacklogId());

        UserStory s = new UserStory();
        s.setTitre(req.titre());
        s.setDescription(req.description());
        s.setCriteresAcceptation(req.criteresAcceptation());
        s.setPriorite(req.priorite());
        s.setStatut(req.statut() != null ? req.statut() : StatutUserStory.TO_DO);
        s.setProductBacklog(backlog);
        s.setEpic(resolveEpic(req.epicId(), backlog.getId()));

        return Mapper.toResponse(storyRepo.save(s));
    }

    @Transactional
    public UserStoryResponse update(Long id, UserStoryRequest req) {
        UserStory s = getEntity(id);
        s.setTitre(req.titre());
        s.setDescription(req.description());
        s.setCriteresAcceptation(req.criteresAcceptation());
        s.setPriorite(req.priorite());
        if (req.statut() != null) {
            s.setStatut(req.statut());
        }
        s.setEpic(resolveEpic(req.epicId(), s.getProductBacklog().getId()));
        return Mapper.toResponse(s);
    }

    @Transactional(readOnly = true)
    public UserStoryResponse findById(Long id) {
        return Mapper.toResponse(getEntity(id));
    }

    // Liste d'un backlog triée : FORT, puis MOYENNE, puis FAIBLE
    @Transactional(readOnly = true)
    public List<UserStoryResponse> findByBacklog(Long backlogId, Priorite priorite) {
        backlogService.getEntity(backlogId);
        List<UserStory> stories = (priorite == null)
                ? storyRepo.findByProductBacklogId(backlogId)
                : storyRepo.findByProductBacklogIdAndPriorite(backlogId, priorite);
        return sortedResponses(stories);
    }

    @Transactional(readOnly = true)
    public List<UserStoryResponse> findByEpic(Long epicId) {
        epicService.getEntity(epicId);
        return sortedResponses(storyRepo.findByEpicId(epicId));
    }

    @Transactional
    public UserStoryResponse changePriorite(Long id, Priorite priorite) {
        UserStory s = getEntity(id);
        s.setPriorite(priorite);
        return Mapper.toResponse(s);
    }

    @Transactional
    public UserStoryResponse linkToEpic(Long storyId, Long epicId) {
        UserStory s = getEntity(storyId);
        s.setEpic(resolveEpic(epicId, s.getProductBacklog().getId()));
        return Mapper.toResponse(s);
    }

    public void delete(Long id) {
        getEntity(id);
        storyRepo.deleteById(id);
    }

    // ---------- méthodes privées ----------

    private UserStory getEntity(Long id) {
        return storyRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Story introuvable : " + id));
    }

    // L'epic doit exister ET appartenir au même Product Backlog que la story
    private Epic resolveEpic(Long epicId, Long backlogId) {
        if (epicId == null) {
            return null;
        }
        Epic epic = epicService.getEntity(epicId);
        if (!epic.getProductBacklog().getId().equals(backlogId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Cet epic n'appartient pas au même Product Backlog");
        }
        return epic;
    }

    private List<UserStoryResponse> sortedResponses(List<UserStory> stories) {
        return stories.stream()
                .sorted(Comparator.comparingInt((UserStory s) -> s.getPriorite().getNiveau()).reversed())
                .map(Mapper::toResponse)
                .toList();
    }
}