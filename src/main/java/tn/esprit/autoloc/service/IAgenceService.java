package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;


public interface IAgenceService extends IGenericService<Agence, Long> {
    boolean hasVehicules(Long id);
    Agence findByNom(String nom);
    List<Agence> findByAdresseContaining(String adresse);
    List<AgenceVehiculesDTO> findAllAvecNombreVehicules();

    /**
     * Compare l'effectif déclaré de chaque agence à son nombre réel d'employés
     * et rapporte les incohérences.
     */
    void controlerEffectif();
}
