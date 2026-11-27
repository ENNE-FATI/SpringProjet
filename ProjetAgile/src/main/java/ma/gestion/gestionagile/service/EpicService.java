package ma.gestion.gestionagile.service;

import ma.gestion.gestionagile.dto.EpicRequest;
import ma.gestion.gestionagile.dto.EpicResponse;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.EpicRepository;
import ma.gestion.gestionagile.repository.UserStoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EpicService {

    private final EpicRepository epicRepo;
    private final UserStoryRepository storyRepo;
    private final ProductBacklogService backlogService;

    public EpicService(EpicRepository epicRepo,
                       UserStoryRepository storyRepo,
                       ProductBacklogService backlogService) {
        this.epicRepo = epicRepo;
        this.storyRepo = storyRepo;
        this.backlogService = backlogService;
    }

    @Transactional
    public EpicResponse create(EpicRequest req) {
        ProductBacklog backlog = backlogService.getEntity(req.productBacklogId());
        Epic e = new Epic();
        e.setTitre(req.titre());
        e.setDescription(req.description());
        e.setProductBacklog(backlog);
        return Mapper.toResponse(epicRepo.save(e));
    }

    @Transactional(readOnly = true)
    public List<EpicResponse> find(Long productBacklogId) {
        List<Epic> epics = (productBacklogId == null)
                ? epicRepo.findAll()
                : epicRepo.findByProductBacklogId(productBacklogId);
        return epics.stream().map(Mapper::toResponse).toList();
    }

    public Epic getEntity(Long id) {
        return epicRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Epic introuvable : " + id));
    }

    @Transactional
    public void delete(Long id) {
        Epic epic = getEntity(id);
        storyRepo.findByEpicId(id).forEach(s -> s.setEpic(null));
        epicRepo.delete(epic);
    }
}