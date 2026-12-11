package tn.esprit.autoloc.repository.dto;

/**
 * Projection JPQL : une agence et son nombre de véhicules.
 */
public record AgenceVehiculesDTO(Long idAgence, String nom, Long nombreVehicules) {
}
