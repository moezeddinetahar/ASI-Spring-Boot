package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
    @Mapping(source = "agence.idAgence", target = "idAgence")
    VehiculeDTO toDTO(Vehicule vehicule);

    @Mapping(target = "agence", expression = "java(agenceFromId(dto.getIdAgence()))")
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    List<VehiculeDTO> toDTOList(List<Vehicule> vehicules);

    default Agence agenceFromId(Long idAgence) {
        if (idAgence == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(idAgence);
        return agence;
    }
}
