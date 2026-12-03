package ma.gestion.gestionagile.entity;

import ma.gestion.gestionagile.enums.TypeRole;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeRole type;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne(optional = false)
    private Projet projet;
}