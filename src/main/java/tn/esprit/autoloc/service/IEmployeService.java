
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.enums.RoleEmploye;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import java.util.List;

public interface IEmployeService {

    EmployeDTO create(EmployeDTO employeDTO);

    EmployeDTO findById(Long id);

    List<EmployeDTO> findAll();

    EmployeDTO update(Long id, EmployeDTO employeDTO);

    void deleteById(Long id);

    void affecterEmployeAAgence(Long employeId, Long agenceId);

    void desaffecterEmployeDeAgence(Long employeId);

    List<EmployeDTO> findByAgenceNom(String nomAgence);

    List<EmployeDTO> findByAgenceIdAndRole(Long agenceId, RoleEmploye role);

    List<EmployeDTO> findByNomContaining(String nom);

}
