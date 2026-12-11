package tn.esprit.autoloc.repository.dto;

/**
 * Projection JPQL : une agence, son effectif déclaré, son nombre de véhicules
 * et son nombre réel d'employés.
 * Types objets (Integer, Long) : ce sont ceux que Hibernate passe au constructeur.
 */
public record AgenceVehiculesDTO(Long idAgence, String nom, Integer effectif,
                                 Long nombreVehicules, Long nbEmployes) {

    public boolean effectifCoherent() {
        return effectif != null && nbEmployes != null && effectif.longValue() == nbEmployes;
    }
}
