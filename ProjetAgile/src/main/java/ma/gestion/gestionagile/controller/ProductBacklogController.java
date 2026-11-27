package ma.gestion.gestionagile.controller;

import jakarta.validation.Valid;
import ma.gestion.gestionagile.dto.ProductBacklogRequest;
import ma.gestion.gestionagile.dto.ProductBacklogResponse;
import ma.gestion.gestionagile.dto.UserStoryResponse;
import ma.gestion.gestionagile.enums.Priorite;
import ma.gestion.gestionagile.service.ProductBacklogService;
import ma.gestion.gestionagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-backlogs")
public class ProductBacklogController {

    private final ProductBacklogService service;
    private final UserStoryService storyService;

    public ProductBacklogController(ProductBacklogService service, UserStoryService storyService) {
        this.service = service;
        this.storyService = storyService;
    }

    @PostMapping
    public ResponseEntity<ProductBacklogResponse> create(@Valid @RequestBody ProductBacklogRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }

    @GetMapping
    public List<ProductBacklogResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductBacklogResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    // /api/product-backlogs/1/user-stories?priorite=FORT
    @GetMapping("/{id}/user-stories")
    public List<UserStoryResponse> userStories(@PathVariable Long id,
                                               @RequestParam(required = false) Priorite priorite) {
        return storyService.findByBacklog(id, priorite);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}