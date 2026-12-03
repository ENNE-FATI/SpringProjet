package ma.gestion.gestionagile.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestionagile.dto.ProductBacklogDto;
import ma.gestion.gestionagile.entity.Epic;
import ma.gestion.gestionagile.entity.ProductBacklog;
import ma.gestion.gestionagile.entity.Projet;
import ma.gestion.gestionagile.mapper.Mapper;
import ma.gestion.gestionagile.repository.EpicRepository;
import ma.gestion.gestionagile.repository.ProductBacklogRepository;
import ma.gestion.gestionagile.repository.ProjetRepository;

@Service
@RequiredArgsConstructor
public class ProductBacklogService {

    private final ProductBacklogRepository productBacklogRepository;
    private final EpicRepository epicRepository;
    private final ProjetRepository projetRepository;
    private final Mapper mapper;

    // Règle métier : tout Product Backlog est créé avec son Epic par défaut
    @Transactional
    public ProductBacklogDto creer(ProductBacklogDto dto) {
        Projet projet = projetRepository.findById(dto.getProjetId()).orElseThrow();
        ProductBacklog backlog = productBacklogRepository.save(mapper.toBacklog(dto, projet));

        epicRepository.save(Epic.builder()
                .titre("Epic par défaut")
                .description("Reçoit les User Stories sans Epic")
                .parDefaut(true)
                .productBacklog(backlog)
                .build());

        return mapper.toBacklogDto(backlog);
    }

    @Transactional(readOnly = true)
    public ProductBacklogDto trouverParProjet(Long projetId) {
        return productBacklogRepository.findByProjetId(projetId)
                .map(mapper::toBacklogDto)
                .orElseThrow();
    }
}