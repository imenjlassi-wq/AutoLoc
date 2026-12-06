package tn.esprit.autoloc.service.impl;
import java.time.LocalDate;
import java.util.List;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.enums.StatutVehicule;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private static final String AGENCE = "Agence";
    private static final String VEHICULE = "Vehicule";

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeDTO create(VehiculeDTO dto) {

        if (dto.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau véhicule ne doit pas avoir d'identifiant");
        }

        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(AGENCE, dto.getAgenceId()));

            vehicule.setAgence(agence);
        }

        Vehicule saved = vehiculeRepository.save(vehicule);

        return vehiculeMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO findById(Long id) {

        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE, id));

        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAll() {

        return vehiculeRepository.findAll()
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO dto) {

        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE, id));

        existant.setImmatriculation(dto.getImmatriculation());
        existant.setMarque(dto.getMarque());
        existant.setModele(dto.getModele());

        Vehicule donnees = vehiculeMapper.toEntity(dto);

        existant.setCategorie(donnees.getCategorie());
        existant.setTarifJournalier(dto.getTarifJournalier());
        existant.setStatut(donnees.getStatut());

        if (dto.getAgenceId() != null) {
            Agence agence = agenceRepository.findById(dto.getAgenceId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(AGENCE, dto.getAgenceId()));

            existant.setAgence(agence);
        } else {
            existant.setAgence(null);
        }

        Vehicule updated = vehiculeRepository.save(existant);

        return vehiculeMapper.toDto(updated);
    }

    @Override
    public void deleteById(Long id) {

        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException(VEHICULE, id);
        }

        vehiculeRepository.deleteById(id);
    }

    @Override
    public void affecterVehiculeAAgence(Long vehiculeId, Long agenceId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE, vehiculeId));

        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(AGENCE, agenceId));

        vehicule.setAgence(agence);

        vehiculeRepository.saveAndFlush(vehicule);
    }

    @Override
    public void desaffecterVehiculeDeAgence(Long vehiculeId) {

        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(VEHICULE, vehiculeId));

        if (vehicule.getAgence() == null) {
            throw new IllegalStateException(
                    "Ce véhicule n'est actuellement affecté à aucune agence");
        }

        vehicule.setAgence(null);

        vehiculeRepository.saveAndFlush(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByAgenceVille(String ville) {
        return vehiculeRepository.findByAgence_Ville(ville)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByStatutAndAgenceId(
            StatutVehicule statut, Long agenceId) {
        return vehiculeRepository
                .findByStatutAndAgence_Id(statut, agenceId)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VehiculeDTO> findByStatut(
            StatutVehicule statut, Pageable pageable) {
        return vehiculeRepository.findByStatut(statut, pageable)
                .map(vehiculeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByAgenceVilleAndCategorie(
            String ville, CategorieVehicule categorie) {
        return vehiculeRepository
                .findByAgence_VilleAndCategorie(ville, categorie)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIdVehiculeAndStatut(
            Long vehiculeId, StatutVehicule statut) {
        return vehiculeRepository
                .existsByIdVehiculeAndStatut(vehiculeId, statut);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByTarifJournalierLessThan(
            BigDecimal tarif) {
        return vehiculeRepository
                .findByTarifJournalierLessThan(tarif)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByTarifJournalierGreaterThan(
            BigDecimal tarif) {
        return vehiculeRepository
                .findByTarifJournalierGreaterThan(tarif)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAllByOrderByTarifJournalierAsc() {
        return vehiculeRepository
                .findAllByOrderByTarifJournalierAsc()
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherVehiculesDisponibles(
            String ville,
            CategorieVehicule categorie,
            LocalDate dateDebut,
            LocalDate dateFin) {

        return vehiculeRepository.rechercherVehiculesDisponibles(
                        ville, categorie, dateDebut, dateFin)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> trouverVehiculesAReleaser(LocalDate date) {

        return vehiculeRepository.trouverVehiculesAReleaser(date)
                .stream()
                .map(vehiculeMapper::toDto)
                .toList();
    }
}
