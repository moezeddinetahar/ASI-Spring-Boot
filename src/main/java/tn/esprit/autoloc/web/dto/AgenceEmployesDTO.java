package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
public class AgenceEmployesDTO extends AgenceDTO {
    @Valid
    private Set<EmployeDTO> employes;
}
