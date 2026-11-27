package ma.gestion.gestionagile.entity;

import jakarta.persistence.*;
import ma.gestion.gestionagile.enums.Priorite;
import ma.gestion.gestionagile.enums.StatutUserStory;

@Entity
@Table(name = "user_story")
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 1000)
    private String description;

    @Column(length = 1000)
    private String criteresAcceptation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priorite priorite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutUserStory statut = StatutUserStory.TO_DO;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id")
    private ProductBacklog productBacklog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "epic_id")
    private Epic epic;

    public UserStory() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCriteresAcceptation() { return criteresAcceptation; }
    public void setCriteresAcceptation(String c) { this.criteresAcceptation = c; }
    public Priorite getPriorite() { return priorite; }
    public void setPriorite(Priorite priorite) { this.priorite = priorite; }
    public StatutUserStory getStatut() { return statut; }
    public void setStatut(StatutUserStory statut) { this.statut = statut; }
    public ProductBacklog getProductBacklog() { return productBacklog; }
    public void setProductBacklog(ProductBacklog productBacklog) { this.productBacklog = productBacklog; }
    public Epic getEpic() { return epic; }
    public void setEpic(Epic epic) { this.epic = epic; }
}