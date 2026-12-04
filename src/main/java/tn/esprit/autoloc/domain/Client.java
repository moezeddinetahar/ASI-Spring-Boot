package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column(nullable = false, length = 50)
    @jakarta.validation.constraints.NotBlank(message = "Le nom est obligatoire.")
    @jakarta.validation.constraints.Size(max = 50, message = "Le nom ne doit pas dépasser 50 caractères.")
    private String nom;

    @Column(nullable = false, length = 50)
    @jakarta.validation.constraints.NotBlank(message = "Le prénom est obligatoire.")
    @jakarta.validation.constraints.Size(max = 50, message = "Le prénom ne doit pas dépasser 50 caractères.")
    private String prenom;

    @Column(nullable = false, unique = true, length = 100)
    @jakarta.validation.constraints.NotBlank(message = "L'email est obligatoire.")
    @jakarta.validation.constraints.Email(message = "L'adresse email est invalide.")
    @jakarta.validation.constraints.Size(max = 100)
    private String email;

    @Column(length = 20)
    private String telephone;

    @Column(nullable = false, unique = true, length = 30)
    @jakarta.validation.constraints.NotBlank(message = "Le numéro de permis est obligatoire.")
    @jakarta.validation.constraints.Size(max = 30)
    private String numPermis;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date d'inscription est obligatoire.")
    private LocalDate dateInscription;

    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @JsonIgnore
    private Set<Reservation> reservations;
}
