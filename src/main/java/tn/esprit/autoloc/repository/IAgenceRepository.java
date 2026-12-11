package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContaining(String adresse);

    // LEFT JOIN : les agences sans véhicule ni employé sont aussi retournées (avec 0)
    // COUNT(DISTINCT ...) : les deux jointures multiplient les lignes, on ne compte chaque élément qu'une fois
    @Query("""
            SELECT new tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO(
                a.idAgence, a.nom, a.effectif, COUNT(DISTINCT v.idVehicule), COUNT(DISTINCT e.idEmploye))
            FROM Agence a LEFT JOIN a.vehicules v LEFT JOIN a.employes e
            GROUP BY a.idAgence, a.nom, a.effectif
            """)
    List<AgenceVehiculesDTO> findAllAvecNombreVehiculesEtEmployes();
}
