
package tn.esprit.autoloc.service.impl;

import java.time.LocalDate;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;

import tn.esprit.autoloc.exception.ResourceNotFoundException;

import tn.esprit.autoloc.repository.IContratRepository;

import tn.esprit.autoloc.service.IContratService;

import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import tn.esprit.autoloc.web.mapper.ContratMapper;
import tn.esprit.autoloc.web.mapper.PaiementMapper;
import tn.esprit.autoloc.web.dto.ChiffreAffaireAgenceDTO;
@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;

    private final ContratMapper contratMapper;

    private final PaiementMapper paiementMapper;

    // CREATE
    @Override
    public ContratDTO create(ContratDTO dto) {

        if (dto.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant"
            );
        }

        // Conversion DTO vers Entity
        Contrat contrat = contratMapper.toEntity(dto);

        // Initialisation de la liste des paiements
        if (dto.getPaiements() != null) {

            for (PaiementDTO paiementDTO : dto.getPaiements()) {

                Paiement paiement =
                        paiementMapper.toEntity(paiementDTO);

                // Association du paiement au contrat
                contrat.addPaiement(paiement);
            }
        }

        // Sauvegarde du contrat et de ses paiements
        Contrat contratSaved =
                contratRepository.save(contrat);

        return contratMapper.toDto(contratSaved);
    }

    // FIND BY ID
    @Override
    @Transactional(readOnly = true)
    public ContratDTO findById(Long id) {

        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Contrat", id)
                );

        return contratMapper.toDto(contrat);
    }

    // FIND ALL
    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> findAll() {

        return contratRepository.findAll()
                .stream()
                .map(contratMapper::toDto)
                .toList();
    }

    // UPDATE
    @Override
    public ContratDTO update(Long id, ContratDTO dto) {

        Contrat existant = contratRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Contrat", id)
                );

        existant.setDateSignature(dto.getDateSignature());

        existant.setMontantTotal(dto.getMontantTotal());

        if (dto.getValide() != null) {
            existant.setValide(dto.getValide());
        }

        Contrat contratUpdated =
                contratRepository.save(existant);

        return contratMapper.toDto(contratUpdated);
    }

    // DELETE
    @Override
    public void deleteById(Long id) {

        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }

        contratRepository.deleteById(id);
    }
    // Calculer le chiffre d'affaires par agence
    @Override
    @Transactional(readOnly = true)
    public List<ChiffreAffaireAgenceDTO> calculerChiffreAffaireParAgence() {
        return contratRepository.calculerChiffreAffaireParAgence();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Contrat> trouverContratsAEcheanceProche(
            LocalDate aujourdhui,
            LocalDate dateLimite) {
        return contratRepository.trouverContratsAEcheanceProche(
                aujourdhui, dateLimite);
    }
}
