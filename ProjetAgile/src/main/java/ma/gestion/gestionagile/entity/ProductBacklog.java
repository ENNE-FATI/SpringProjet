package ma.gestion.gestionagile.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product_backlog")
public class ProductBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @OneToMany(mappedBy = "productBacklog")
    private List<Epic> epics = new ArrayList<>();

    @OneToMany(mappedBy = "productBacklog")
    private List<UserStory> userStories = new ArrayList<>();

    public ProductBacklog() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public List<Epic> getEpics() { return epics; }
    public void setEpics(List<Epic> epics) { this.epics = epics; }
    public List<UserStory> getUserStories() { return userStories; }
    public void setUserStories(List<UserStory> userStories) { this.userStories = userStories; }
}