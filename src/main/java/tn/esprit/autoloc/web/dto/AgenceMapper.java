package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {
    AgenceDTO toDTO(Agence agence);

    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence fromDTO(AgenceDTO agenceDTO);

    List<AgenceDTO> toDTOList(List<Agence> agences);

    List<Agence> fromDTOList(List<AgenceDTO> agencesDTO);
}
