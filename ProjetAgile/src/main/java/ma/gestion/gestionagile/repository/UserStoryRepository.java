package ma.gestion.gestionagile.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.gestion.gestionagile.entity.UserStory;
import ma.gestion.gestionagile.enums.Moscow;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {

    List<UserStory> findByEpicId(Long epicId);

    // Toutes les User Stories d'un Product Backlog (via leur Epic)
    List<UserStory> findByEpicProductBacklogId(Long productBacklogId);

    List<UserStory> findByEpicProductBacklogIdAndPriorite(Long productBacklogId, Moscow priorite);
}