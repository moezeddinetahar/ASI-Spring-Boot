package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "paiement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiement;

    @Column(nullable = false, precision = 10, scale = 2)
    @jakarta.validation.constraints.NotNull(message = "Le montant est obligatoire.")
    @jakarta.validation.constraints.DecimalMin(value = "0.01", message = "Le montant doit être positif.")
    private BigDecimal montant;

    @Column(nullable = false)
    @jakarta.validation.constraints.NotNull(message = "La date du paiement est obligatoire.")
    private LocalDate datePaiement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @jakarta.validation.constraints.NotNull(message = "Le mode de paiement est obligatoire.")
    private ModePaiement modePaiement;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contrat_id")
    @JsonBackReference("contrat-paiements")
    private Contrat contrat;
}
