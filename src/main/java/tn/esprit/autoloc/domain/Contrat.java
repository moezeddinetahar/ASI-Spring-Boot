package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date de signature est obligatoire.")
    private LocalDate dateSignature;

    @Column(nullable = false, precision = 10, scale = 2)
    @jakarta.validation.constraints.NotNull(message = "Le montant total est obligatoire.")
    @jakarta.validation.constraints.DecimalMin(value = "0.01", message = "Le montant total doit être positif.")
    private BigDecimal montantTotal;

    @Column(nullable = false)
    private boolean valide;


    @OneToMany(mappedBy = "contrat", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JsonManagedReference("contrat-paiements")
    private Set<Paiement> paiements;

    @OneToOne(mappedBy = "contrat")
    @JsonIgnore
    private Reservation reservation;
}
