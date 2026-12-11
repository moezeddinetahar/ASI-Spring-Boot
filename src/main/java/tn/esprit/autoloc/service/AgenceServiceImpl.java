package tn.esprit.autoloc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultiChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

@Service
@Primary
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService, IAgenceSimulation, IAgenceEmployes {

    private final IVehiculeService vehiculeService;
    private final IEmployeService employeService;

    public AgenceServiceImpl(IAgenceRepository repository, IVehiculeService vehiculeService,
                             IEmployeService employeService) {
        super(repository);
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence agence) {
        return agence.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setAdresse(source.getAdresse());
        target.setVille(source.getVille());
        target.setTelephone(source.getTelephone());
        target.setEffectif(source.getEffectif());
        // les véhicules ne sont pas copiés : ils se gèrent via leur propre service
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = findById(id);
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }

    private IAgenceRepository getRepository() {
        return (IAgenceRepository) repository;
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = getRepository().findByNom(nom);
        if (agences.isEmpty()) {
            throw new ResourceNotFoundException(getEntityName(), "le nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultiChoicesException(getEntityName(), "le nom", nom);
        }
        return agences.get(0);
    }

    @Override
    public List<AgenceVehiculesDTO> findAllAvecNombreVehicules() {
        return getRepository().findAllAvecNombreVehicules();
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return getRepository().findByAdresseContaining(adresse);
    }

    @ReportBehavior(type = ReportType.HYBRID)
    public String simuler(Agence agence, int nbJours, VehiculeOffre offre) {
        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);
        Rapport rapport = rapportFactory.creer(getClass());
        rapport.entete(agence);

        double total = 0;
        if (agence.getVehicules() != null) {
            for (Vehicule vehicule : agence.getVehicules()) {
                total += vehiculeService.calculTarif(vehicule, nbJours, offre);
            }
        }

        rapport.total(total);
        return rapport.contenu();
    }

    /**
     * Étape 12 : mise à jour de l'agence + insertion de ses nouveaux employés.
     * Étape 17 : @Transactional -> tout réussit ou tout est annulé (rollback sur RuntimeException).
     */
    @Override
    @Transactional
    public Agence updateAvecEmployes(Long id, Agence agence) {
        // 1. mettre à jour d'abord l'agence (lève 404 / 400 si id inconnu ou champs invalides)
        Agence existante = update(id, agence);

        // 2. insérer les employés via le service des employés
        //    (lève IllegalArgumentException si un employé est invalide)
        var nouveaux = agence.getEmployes() == null ? new java.util.ArrayList<Employe>()
                                                    : new java.util.ArrayList<>(agence.getEmployes());
        for (Employe employe : nouveaux) {
            existante.addEmployee(employe);        // symétrie + côté propriétaire renseigné
            employeService.create(employe);
        }

        // 3. mettre à jour l'effectif avec la taille de la liste
        existante.setEffectif(nouveaux.size());
        return repository.save(existante);
    }
}
