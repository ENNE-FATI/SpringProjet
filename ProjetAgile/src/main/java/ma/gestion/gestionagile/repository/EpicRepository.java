package ma.gestion.gestionagile.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.gestion.gestionagile.entity.Epic;

public interface EpicRepository extends JpaRepository<Epic, Long> {

    List<Epic> findByProductBacklogId(Long productBacklogId);

    // L'Epic par défaut d'un Product Backlog
    Optional<Epic> findByProductBacklogIdAndParDefautTrue(Long productBacklogId);
}