package ma.gestion.gestionagile.service;

import ma.gestion.gestionagile.dto.ProductBacklogRequest;
import ma.gestion.gestionagile.dto.ProductBacklogResponse;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.EpicRepository;
import ma.gestion.gestionagile.repository.ProductBacklogRepository;
import ma.gestion.gestionagile.repository.UserStoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductBacklogService {

    private final ProductBacklogRepository backlogRepo;
    private final EpicRepository epicRepo;
    private final UserStoryRepository storyRepo;

    public ProductBacklogService(ProductBacklogRepository backlogRepo,
                                 EpicRepository epicRepo,
                                 UserStoryRepository storyRepo) {
        this.backlogRepo = backlogRepo;
        this.epicRepo = epicRepo;
        this.storyRepo = storyRepo;
    }

    public ProductBacklogResponse create(ProductBacklogRequest req) {
        ProductBacklog b = new ProductBacklog();
        b.setNom(req.nom());
        return Mapper.toResponse(backlogRepo.save(b));
    }

    public List<ProductBacklogResponse> findAll() {
        return backlogRepo.findAll().stream().map(Mapper::toResponse).toList();
    }

    public ProductBacklogResponse findById(Long id) {
        return Mapper.toResponse(getEntity(id));
    }

    public ProductBacklog getEntity(Long id) {
        return backlogRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product Backlog introuvable : " + id));
    }

    // Supprime d'abord les stories, puis les epics, puis le backlog (clés étrangères)
    @Transactional
    public void delete(Long id) {
        getEntity(id);
        storyRepo.deleteByProductBacklogId(id);
        epicRepo.deleteByProductBacklogId(id);
        backlogRepo.deleteById(id);
    }
}