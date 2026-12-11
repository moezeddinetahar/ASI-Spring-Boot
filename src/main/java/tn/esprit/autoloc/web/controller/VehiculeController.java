package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeMapper;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService service;
    private final VehiculeMapper vehiculeMapper;

    @Operation(summary = "Lister les véhicules")
    @GetMapping
    public List<VehiculeDTO> findAll() {
        return vehiculeMapper.toDTOList(service.findAll());
    }

    @Operation(summary = "Rechercher les véhicules à partir d'un tarif journalier minimum")
    @GetMapping("/tarif-minimum")
    public List<VehiculeDTO> findByTarifJournalierMinimum(@RequestParam BigDecimal valeur) {
        return vehiculeMapper.toDTOList(service.findByTarifJournalierGreaterThanEqual(valeur));
    }

    @Operation(summary = "Rechercher un véhicule par son immatriculation")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/immatriculation/{immatriculation}")
    public VehiculeDTO findByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeMapper.toDTO(service.findByImmatriculation(immatriculation));
    }

    @Operation(summary = "Lister les véhicules des agences ayant un effectif minimum")
    @GetMapping("/effectif-agence")
    public List<VehiculeDTO> findByEffectifAgenceMinimum(@RequestParam int effectif) {
        return vehiculeMapper.toDTOList(service.findByEffectifAgenceMinimum(effectif));
    }

    @Operation(summary = "Lister les marques")
    @GetMapping("/marques")
    public List<String> findMarques() {
        return service.findMarques();
    }

    @Operation(summary = "Lister les véhicules dont le tarif est supérieur à la moyenne")
    @GetMapping("/tarif-superieur-moyenne")
    public List<VehiculeDTO> findTarifSuperieurALaMoyenne() {
        return vehiculeMapper.toDTOList(service.findTarifSuperieurALaMoyenne());
    }

    @Operation(summary = "Créer un véhicule par défaut (immatriculation basée sur la date courante)")
    @PostMapping("/defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO createParDefaut() {
        return vehiculeMapper.toDTO(service.createParDefaut());
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeDTO findById(@Parameter(description = "Identifiant") @PathVariable Long id) {
        return vehiculeMapper.toDTO(service.findById(id));
    }

    @Operation(summary = "Créer un véhicule")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeMapper.toDTO(service.create(vehiculeMapper.toEntity(dto)));
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO dto) {
        return vehiculeMapper.toDTO(service.update(id, vehiculeMapper.toEntity(dto)));
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { service.deleteById(id); }

    @PutMapping("/desaffecte/{id}")
    public VehiculeDTO desaffecte(@PathVariable Long id) {
        return vehiculeMapper.toDTO(service.desaffecte(id));
    }

    @PutMapping("/affecte/{id}/{idAgence}")
    public VehiculeDTO affecte(@PathVariable Long id, @PathVariable Long idAgence) {
        return vehiculeMapper.toDTO(service.affecte(id, idAgence));
    }

    @PutMapping("/{id}/equipement/{idEquipement}")
    public VehiculeDTO affecteEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDTO(service.affecteEquipemment(id, idEquipement));
    }
}
