
package tn.esprit.autoloc.web.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import tn.esprit.autoloc.domain.enums.ModePaiement;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementDTO {

    private Long id;

    private BigDecimal montant;

    private LocalDate datePaiement;

    private ModePaiement modePaiement;

    // Identifiant du contrat associé au paiement
    private Long contratId;

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }
}
