package tn.esprit.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Maintenance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMaintenance;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date de début est obligatoire.")
    private LocalDate dateDebut;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date de fin est obligatoire.")
    private LocalDate dateFin;

    @Column(length = 255)
    @jakarta.validation.constraints.Size(max = 255, message = "La description ne doit pas dépasser 255 caractères.")
    private String description;


    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "vehicule_id")
    private Vehicule vehicule;
}
