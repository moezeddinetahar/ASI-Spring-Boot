package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.MultiChoicesException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasicAgenceServiceImpl implements IAgenceService {
    private final IAgenceRepository repository;

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom()) && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public Agence create(Agence agence) {
        if(agence.getIdAgence() != null){
            throw new IllegalArgumentException("identifient de l'agence doit etre null !!!");
        }
        if(!check(agence,true)){
            throw new IllegalArgumentException("champs obligatoires !!!");
        }
        return repository.save(agence);
    }

    @Override
    public Agence findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Agence",id.toString()));
    }

    public List<Agence> findAll() {
        return repository.findAll();
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existante = findById(id);

        if (!check(agence, false)) {
            throw new IllegalArgumentException("champs obligatoires !!!");
        }

        existante.setNom(agence.getNom());
        existante.setTelephone(agence.getTelephone());
        existante.setAdresse(agence.getAdresse());
        existante.setVille(agence.getVille());
        existante.setEffectif(agence.getEffectif());

        return repository.save(existante);
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id.toString());
        }
        repository.deleteById(id);
    }

    @Override
    public boolean hasVehicules(Long id) {
        Agence agence = findById(id);
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }

    @Override
    public Agence findByNom(String nom) {
        List<Agence> agences = repository.findByNom(nom);
        if (agences.isEmpty()) {
            throw new ResourceNotFoundException("Agence", "le nom", nom);
        }
        if (agences.size() > 1) {
            throw new MultiChoicesException("Agence", "le nom", nom);
        }
        return agences.get(0);
    }

    @Override
    public List<Agence> findByAdresseContaining(String adresse) {
        return repository.findByAdresseContaining(adresse);
    }

    @Override
    public List<AgenceVehiculesDTO> findAllAvecNombreVehicules() {
        return repository.findAllAvecNombreVehiculesEtEmployes();
    }

    // implémentation de base : pas de planification, pas de rapport
    @Override
    public void controlerEffectif() {
        throw new UnsupportedOperationException("Contrôle de l'effectif non disponible dans l'implémentation de base");
    }
}
