package tn.esprit.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date de début est obligatoire.")
    private LocalDate dateDebut;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date de fin est obligatoire.")
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @jakarta.validation.constraints.NotNull(message = "Le statut est obligatoire.")
    private StatutReservation statut;


    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "vehicule_id")
    private Vehicule vehicule;


    @OneToOne
    @JoinColumn(name = "contrat_id")
    private Contrat contrat;
}
