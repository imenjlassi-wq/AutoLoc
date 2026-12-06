
package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.enums.RoleEmploye;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmployeServiceTest {

    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IAgenceRepository agenceRepository;

    @Test
    void testCreateFindAllFindByIdAndDelete() {

        // 1. Récupérer une agence existante
        Agence agence = agenceRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "Aucune agence trouvée. Crée une agence d'abord."
                ));

        Long agenceId = agence.getId();

        System.out.println("ID agence : " + agenceId);

        // 2. CREATE : créer un employé
        EmployeDTO employeDTO = new EmployeDTO();

        employeDTO.setNom("Jlassi");
        employeDTO.setPrenom("Imen");
        employeDTO.setRole(String.valueOf(RoleEmploye.values()[0]));
        employeDTO.setAgenceId(agenceId);

        EmployeDTO employeCree = employeService.create(employeDTO);

        assertNotNull(employeCree);
        assertNotNull(employeCree.getId());
        assertEquals("Jlassi", employeCree.getNom());
        assertEquals("Imen", employeCree.getPrenom());
        assertEquals(agenceId, employeCree.getAgenceId());

        Long employeId = employeCree.getId();

        System.out.println("CREATE : Employé ajouté");
        System.out.println("ID employé : " + employeId);
        System.out.println("Nom : " + employeCree.getNom());
        System.out.println("Prénom : " + employeCree.getPrenom());
        System.out.println("Rôle : " + employeCree.getRole());
        System.out.println("ID agence : " + employeCree.getAgenceId());

        // 3. FIND BY ID
        EmployeDTO employeTrouve = employeService.findById(employeId);

        assertNotNull(employeTrouve);
        assertEquals(employeId, employeTrouve.getId());
        assertEquals("Jlassi", employeTrouve.getNom());
        assertEquals("Imen", employeTrouve.getPrenom());
        assertEquals(agenceId, employeTrouve.getAgenceId());

        System.out.println("FIND BY ID : "
                + employeTrouve.getNom() + " "
                + employeTrouve.getPrenom());

        // 4. FIND ALL
        var employes = employeService.findAll();

        assertNotNull(employes);

        assertTrue(employes.stream()
                .anyMatch(e -> e.getId().equals(employeId)));

        System.out.println("FIND ALL : "
                + employes.size() + " employé(s)");

        // 5. DELETE
        employeService.deleteById(employeId);

        assertFalse(employeService.findAll().stream()
                .anyMatch(e -> e.getId().equals(employeId)));

        System.out.println("DELETE : Employé supprimé");
    }
}
