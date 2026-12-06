
package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

@Mapper(
        componentModel = "spring",
        uses = PaiementMapper.class
)
public interface ContratMapper {

    @Mapping(target = "reservationId", source = "reservation.id")
    @Mapping(target = "paiements", source = "paiements")
    ContratDTO toDto(Contrat contrat);

    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);
}
