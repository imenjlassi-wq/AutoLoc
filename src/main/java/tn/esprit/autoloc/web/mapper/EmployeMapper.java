
package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(source = "agence.id", target = "agenceId")
    EmployeDTO toDTO(Employe employe);

    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO employeDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntityFromDTO(EmployeDTO employeDTO,
                             @MappingTarget Employe employe);
}
