
package tn.esprit.autoloc.service.impl;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.enums.RoleEmploye;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private static final String AGENCE = "Agence";
    private static final String EMPLOYE = "Employe";

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeDTO create(EmployeDTO employeDTO) {

        if (employeDTO.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel employé ne doit pas avoir d'identifiant");
        }

        Employe employe = employeMapper.toEntity(employeDTO);

        if (employeDTO.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(employeDTO.getAgenceId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            AGENCE, employeDTO.getAgenceId()));
            employe.setAgence(agence);
        }

        return employeMapper.toDTO(employeRepository.save(employe));
    }

    @Override
    public EmployeDTO findById(Long id) {

        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE, id));

        return employeMapper.toDTO(employe);
    }

    @Override
    public List<EmployeDTO> findAll() {

        return employeRepository.findAll()
                .stream()
                .map(employeMapper::toDTO)
                .toList();
    }

    @Override
    public EmployeDTO update(Long id, EmployeDTO employeDTO) {

        Employe existant = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE, id));

        employeMapper.updateEntityFromDTO(employeDTO, existant);

        if (employeDTO.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(employeDTO.getAgenceId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            AGENCE, employeDTO.getAgenceId()));
            existant.setAgence(agence);
        } else {
            existant.setAgence(null);
        }

        return employeMapper.toDTO(employeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {

        if (!employeRepository.existsById(id)) {
            throw new ResourceNotFoundException(EMPLOYE, id);
        }

        employeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void affecterEmployeAAgence(Long employeId, Long agenceId) {

        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE, employeId));

        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException(AGENCE, agenceId));

        employe.setAgence(agence);
        employeRepository.save(employe);
    }

    @Override
    @Transactional
    public void desaffecterEmployeDeAgence(Long employeId) {

        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException(EMPLOYE, employeId));

        employe.setAgence(null);
        employeRepository.save(employe);
    }
    @Override
    public List<EmployeDTO> findByAgenceNom(String nomAgence) {
        return employeRepository.findByAgence_Nom(nomAgence)
                .stream()
                .map(employeMapper::toDTO)
                .toList();
    }

    @Override
    public List<EmployeDTO> findByAgenceIdAndRole(Long agenceId, RoleEmploye role) {
        return employeRepository.findByAgence_IdAndRole(agenceId, role)
                .stream()
                .map(employeMapper::toDTO)
                .toList();
    }

    @Override
    public List<EmployeDTO> findByNomContaining(String nom) {
        return employeRepository.findByNomContaining(nom)
                .stream()
                .map(employeMapper::toDTO)
                .toList();
    }
}
