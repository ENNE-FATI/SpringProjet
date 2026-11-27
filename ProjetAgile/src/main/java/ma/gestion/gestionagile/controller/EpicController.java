package ma.gestion.gestionagile.controller;

import jakarta.validation.Valid;
import ma.gestion.gestionagile.dto.EpicRequest;
import ma.gestion.gestionagile.dto.EpicResponse;
import ma.gestion.gestionagile.dto.UserStoryResponse;
import ma.gestion.gestionagile.service.EpicService;
import ma.gestion.gestionagile.service.UserStoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epics")
public class EpicController {

    private final EpicService epicService;
    private final UserStoryService storyService;

    public EpicController(EpicService epicService, UserStoryService storyService) {
        this.epicService = epicService;
        this.storyService = storyService;
    }

    @PostMapping
    public ResponseEntity<EpicResponse> create(@Valid @RequestBody EpicRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(epicService.create(req));
    }

    @GetMapping
    public List<EpicResponse> find(@RequestParam(required = false) Long productBacklogId) {
        return epicService.find(productBacklogId);
    }

    @GetMapping("/{id}/user-stories")
    public List<UserStoryResponse> userStories(@PathVariable Long id) {
        return storyService.findByEpic(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        epicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}