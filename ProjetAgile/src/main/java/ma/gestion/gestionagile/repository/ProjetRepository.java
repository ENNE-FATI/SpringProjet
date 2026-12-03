package ma.gestion.gestionagile.repository;

import ma.gestion.gestionagile.entity.Epic;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EpicRepository extends JpaRepository<Epic, Long> {
    List<Epic> findByProductBacklogId(Long productBacklogId);
    void deleteByProductBacklogId(Long productBacklogId);
}