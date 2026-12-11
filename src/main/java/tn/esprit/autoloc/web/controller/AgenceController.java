package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculesDTO;
import tn.esprit.autoloc.service.IAgenceEmployes;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.service.IAgenceSimulation;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.AgenceEmployesDTO;
import tn.esprit.autoloc.web.dto.AgenceMapper;
import tn.esprit.autoloc.web.dto.EmployeMapper;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;
    private final IAgenceSimulation simulation;
    private final IAgenceEmployes agenceEmployes;
    private final AgenceMapper agenceMapper;
    private final EmployeMapper employeMapper;

    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    @GetMapping
    public List<AgenceDTO> findAll() {
        return agenceMapper.toDTOList(agenceService.findAll());
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/{id}")
    public AgenceDTO findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceMapper.toDTO(agenceService.findById(id));
    }

    @Operation(summary = "Créer une agence")
    @ApiResponse(responseCode = "201", description = "Agence créée")
    @ApiResponse(responseCode = "400", description = "Données invalides ou identifiant fourni")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agenceDTO) {
        return agenceMapper.toDTO(agenceService.create(agenceMapper.fromDTO(agenceDTO)));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponse(responseCode = "200", description = "Agence modifiée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public AgenceDTO update(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
                         @Valid @RequestBody AgenceDTO agenceDTO) {
        return agenceMapper.toDTO(agenceService.update(id, agenceMapper.fromDTO(agenceDTO)));
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponse(responseCode = "204", description = "Agence supprimée")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("/{id}/simuler")
    public String simuler(@PathVariable Long id,
                          @RequestParam int jours,
                          @RequestParam VehiculeOffre offre) {
        return simulation.simuler(agenceService.findById(id), jours, offre);
    }

    @Operation(summary = "Mettre à jour une agence et ajouter de nouveaux employés")
    @PutMapping("/{id}/employes")
    public AgenceDTO updateAvecEmployes(@PathVariable Long id,
                                         @Valid @RequestBody AgenceEmployesDTO dto) {
        Agence agence = agenceMapper.fromDTO(dto);
        if (dto.getEmployes() != null) {
            agence.setEmployes(dto.getEmployes().stream()
                    .map(employeMapper::toEntity)
                    .collect(java.util.stream.Collectors.toSet()));
        }
        return agenceMapper.toDTO(agenceEmployes.updateAvecEmployes(id, agence));
    }
    @Operation(summary = "Rechercher une agence par son nom exact")
    @ApiResponse(responseCode = "200", description = "Agence trouvée")
    @ApiResponse(responseCode = "300", description = "Plusieurs agences portent ce nom")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @GetMapping("/recherche-nom")
    public AgenceDTO findByNom(@RequestParam String nom) {
        return agenceMapper.toDTO(agenceService.findByNom(nom));
    }

    @Operation(summary = "Lister les agences avec leur nombre de véhicules")
    @GetMapping("/nombre-vehicules")
    public List<AgenceVehiculesDTO> findAllAvecNombreVehicules() {
        return agenceService.findAllAvecNombreVehicules();
    }

    @Operation(summary = "Rechercher les agences par une partie de leur adresse")
    @GetMapping("/recherche-adresse")
    public List<AgenceDTO> findByAdresseContaining(@RequestParam String adresse) {
        return agenceMapper.toDTOList(agenceService.findByAdresseContaining(adresse));
    }

}
