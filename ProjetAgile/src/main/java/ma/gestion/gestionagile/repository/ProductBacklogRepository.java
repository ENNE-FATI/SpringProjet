package ma.gestion.gestionagile.repository;

import ma.gestion.gestionagile.entity.ProductBacklog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {
}