
package tn.esprit.autoloc.service.impl;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    @Override
    public EquipementDTO create(EquipementDTO dto) {

        if (dto.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel équipement ne doit pas avoir d'identifiant");
        }

        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.getLibelle());

        Equipement saved = equipementRepository.save(equipement);

        return toDTO(saved);
    }

    @Override
    public EquipementDTO findById(Long id) {

        Equipement equipement = equipementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Equipement", id));

        return toDTO(equipement);
    }

    @Override
    public List<EquipementDTO> findAll() {

        return equipementRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public EquipementDTO update(Long id, EquipementDTO dto) {

        Equipement existant = equipementRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Equipement", id));

        existant.setLibelle(dto.getLibelle());

        Equipement updated = equipementRepository.save(existant);

        return toDTO(updated);
    }

    @Override
    public void deleteById(Long id) {

        if (!equipementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }

        equipementRepository.deleteById(id);
    }

    // Conversion Entity vers DTO
    private EquipementDTO toDTO(Equipement equipement) {

        return EquipementDTO.builder()
                .id(equipement.getId())
                .libelle(equipement.getLibelle())
                .build();
    }
}
