package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int jours, VehiculeOffre offre);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarifMinimum);
    Vehicule desaffecte(Long id);
    Vehicule affecte(Long id, Long idAgence);
    Vehicule affecteEquipemment(Long id, Long idEquipement);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByEffectifAgenceMinimum(int effectif);
    List<String> findMarques();
    List<Vehicule> findTarifSuperieurALaMoyenne();
    Vehicule createParDefaut();
}
