package ma.gestion.gestionagile.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.gestion.gestionagile.entity.ProductBacklog;

public interface ProductBacklogRepository extends JpaRepository<ProductBacklog, Long> {

    Optional<ProductBacklog> findByProjetId(Long projetId);
}