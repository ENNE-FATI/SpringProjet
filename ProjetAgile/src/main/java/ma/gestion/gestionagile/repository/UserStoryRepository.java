package ma.gestion.gestionagile.repository;

import ma.gestion.gestionagile.entity.UserStory;
import ma.gestion.gestionagile.enums.Priorite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
    List<UserStory> findByProductBacklogId(Long productBacklogId);
    List<UserStory> findByProductBacklogIdAndPriorite(Long productBacklogId, Priorite priorite);
    List<UserStory> findByEpicId(Long epicId);
    void deleteByProductBacklogId(Long productBacklogId);
}