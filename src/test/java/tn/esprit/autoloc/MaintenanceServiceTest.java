
package tn.esprit.autoloc;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MaintenanceServiceTest {

    @Autowired
    private IMaintenanceService maintenanceService;

    @Autowired
    private IVehiculeRepository vehiculeRepository;

    @Test
    void testCreateFindByIdFindAllUpdateAndDelete() {

        // 1. Récupérer un véhicule existant
        Long vehiculeId = vehiculeRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException(
                        "Aucun véhicule trouvé dans la base de données"))
                .getIdVehicule();

        // 2. CREATE
        MaintenanceDTO dto = MaintenanceDTO.builder()
                .dateDebut(LocalDate.now())
                .dateFin(LocalDate.now().plusDays(5))
                .description("Révision générale du véhicule")
                .vehiculeId(vehiculeId)
                .build();

        MaintenanceDTO maintenanceCreee = maintenanceService.create(dto);

        assertNotNull(maintenanceCreee.getId());
        assertEquals("Révision générale du véhicule",
                maintenanceCreee.getDescription());
        assertEquals(vehiculeId, maintenanceCreee.getVehiculeId());

        Long id = maintenanceCreee.getId();

        System.out.println("CREATE - Maintenance créée, ID : " + id);

        // 3. FIND BY ID
        MaintenanceDTO maintenanceTrouvee =
                maintenanceService.findById(id);

        assertNotNull(maintenanceTrouvee);
        assertEquals(id, maintenanceTrouvee.getId());
        assertEquals("Révision générale du véhicule",
                maintenanceTrouvee.getDescription());

        System.out.println("FIND BY ID - Maintenance trouvée");

        // 4. FIND ALL
        assertTrue(maintenanceService.findAll()
                .stream()
                .anyMatch(m -> m.getId().equals(id)));

        System.out.println("FIND ALL - Maintenance présente dans la liste");

        // 5. UPDATE
        MaintenanceDTO dtoModifie = MaintenanceDTO.builder()
                .dateDebut(LocalDate.now())
                .dateFin(LocalDate.now().plusDays(7))
                .description("Révision et changement des pneus")
                .vehiculeId(vehiculeId)
                .build();

        MaintenanceDTO resultatUpdate =
                maintenanceService.update(id, dtoModifie);

        assertNotNull(resultatUpdate);
        assertEquals(id, resultatUpdate.getId());
        assertEquals("Révision et changement des pneus",
                resultatUpdate.getDescription());
        assertEquals(LocalDate.now().plusDays(7),
                resultatUpdate.getDateFin());
        assertEquals(vehiculeId, resultatUpdate.getVehiculeId());

        System.out.println("UPDATE - Maintenance modifiée");

        // 6. DELETE
        maintenanceService.deleteById(id);

        assertFalse(maintenanceService.findAll()
                .stream()
                .anyMatch(m -> m.getId().equals(id)));

        System.out.println("DELETE - Maintenance supprimée, ID : " + id);
    }
}
