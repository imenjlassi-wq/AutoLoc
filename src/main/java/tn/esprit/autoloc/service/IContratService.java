
package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.ChiffreAffaireAgenceDTO;
public interface IContratService {

    ContratDTO create(ContratDTO dto);

    ContratDTO findById(Long id);

    List<ContratDTO> findAll();

    ContratDTO update(Long id, ContratDTO dto);

    void deleteById(Long id);

    List<ChiffreAffaireAgenceDTO> calculerChiffreAffaireParAgence();
    List<Contrat> trouverContratsAEcheanceProche(
            LocalDate aujourdhui,
            LocalDate dateLimite
    );
}
