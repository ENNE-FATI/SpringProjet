package ma.gestion.gestionagile.entity;

import ma.gestion.gestionagile.enums.Statut;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    @ManyToOne(optional = false)
    private UserStory userStory;

    // Développeur assigné (optionnel)
    @ManyToOne
    private User assigneA;
}