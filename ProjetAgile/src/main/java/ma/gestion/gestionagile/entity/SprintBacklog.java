package ma.gestion.gestionagile.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SprintBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String objectif;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @ManyToOne(optional = false)
    private Projet projet;
}