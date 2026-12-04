package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {
    EmployeDTO toDTO(Employe employe);

    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO dto);

    List<EmployeDTO> toDTOList(List<Employe> employes);
}
