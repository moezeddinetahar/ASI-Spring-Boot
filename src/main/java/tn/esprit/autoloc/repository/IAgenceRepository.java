package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    // LEFT JOIN : les agences sans véhicule sont aussi retournées (avec 0)
    @Query("""
            SELECT new tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO(a.idAgence, a.nom, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<AgenceVehiculesDTO> findAllAvecNombreVehicules();
}
