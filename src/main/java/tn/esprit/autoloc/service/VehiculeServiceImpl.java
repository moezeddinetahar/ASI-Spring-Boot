package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.calcul.OffreStrategy;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    private static final DateTimeFormatter FORMAT_IMMATRICULATION = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    private static final String VALEUR_DEFAUT = "Defaut";
    private static final BigDecimal TARIF_DEFAUT = new BigDecimal("50.00");

    // Spring injecte tous les beans OffreStrategy : clé = nom du bean (standard, weekend, longueDuree)
    private final Map<String, OffreStrategy> offres;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final Clock clock;

    public VehiculeServiceImpl(IVehiculeRepository repository, Map<String, OffreStrategy> offres,
                               IAgenceRepository agenceRepository, IEquipementRepository equipementRepository,
                               Clock clock) {
        super(repository);
        this.offres = offres;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.clock = clock;
    }

    private IVehiculeRepository getRepository() {
        return (IVehiculeRepository) repository;
    }

    @Override
    protected String getEntityName() {
        return "Vehicule";
    }

    @Override
    protected Long getId(Vehicule entity) {
        return entity.getIdVehicule();
    }

    @Override
    protected void setFields(Vehicule source, Vehicule target) {
        target.setImmatriculation(source.getImmatriculation());
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
        target.setAgence(source.getAgence());
    }

    @Override
    public boolean check(Vehicule entity, boolean isNew) {
        return Utils.isNotEmpty(entity.getImmatriculation())
                && Utils.isNotEmpty(entity.getMarque())
                && Utils.isNotEmpty(entity.getModele())
                && entity.getCategorie() != null
                && entity.getStatut() != null
                && entity.getTarifJournalier() != null
                && entity.getTarifJournalier().signum() > 0;
    }


    @Override
    public double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre) {
        OffreStrategy strategie = offres.get(offre.getBeanName());
        if (strategie == null) {
            throw new IllegalArgumentException("Offre non supportée : " + offre);
        }
        return strategie.calculerTotal(vehicule.getTarifJournalier().doubleValue(), nbJours);
    }

    @Override
    public List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarifMinimum) {
        return getRepository().findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarifMinimum);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return getRepository().rechercherParImmatriculation(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName(), "l'immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByEffectifAgenceMinimum(int effectif) {
        return getRepository().rechercherParEffectifAgenceMinimum(effectif);
    }

    @Override
    public List<String> findMarques() {
        return getRepository().listerMarques();
    }

    @Override
    public List<Vehicule> findTarifSuperieurALaMoyenne() {
        return getRepository().rechercherTarifSuperieurALaMoyenne();
    }

    @Override
    public Vehicule createParDefaut() {
        // immatriculation unique : DEF + date/heure courante (17 caractères <= 20)
        String horodatage = LocalDateTime.now(clock).format(FORMAT_IMMATRICULATION);
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation("DEF" + horodatage);
        vehicule.setMarque(VALEUR_DEFAUT);
        vehicule.setModele(VALEUR_DEFAUT);
        vehicule.setCategorie(CategorieVehicule.CITADINE);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        vehicule.setTarifJournalier(TARIF_DEFAUT);
        return create(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecte(Long id) {
        var vehicule = findById(id);
        vehicule.setAgence(null);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecte(Long id, Long idAgence) {
        var vehicule = findById(id);
        var agence = agenceRepository.findById(idAgence).orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence.toString()));
        vehicule.setAgence(agence);
        return repository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affecteEquipemment(Long id, Long idEquipement) {
        var vehicule = findById(id);
        var equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement.toString()));
        // Vehicule est le côté PROPRIÉTAIRE (@JoinTable) : l'ajout se fait ici, pas sur Equipement
        vehicule.getEquipements().add(equipement);
        return repository.save(vehicule);
    }

}
