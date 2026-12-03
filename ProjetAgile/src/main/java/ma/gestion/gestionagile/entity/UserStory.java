package ma.gestion.gestionagile.entity;

import ma.gestion.gestionagile.enums.MoSCoW;
import ma.gestion.gestionagile.enums.Statut;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private String criteresAcceptation;
    private Integer storyPoints;

    @Enumerated(EnumType.STRING)
    private MoSCoW priorite;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    // Jamais nul : Epic choisi, sinon Epic par défaut
    @ManyToOne(optional = false)
    private Epic epic;

    // Nul tant que la User Story n'est pas dans un sprint
    @ManyToOne
    private SprintBacklog sprintBacklog;
}