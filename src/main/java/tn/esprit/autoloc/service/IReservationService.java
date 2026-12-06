
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.dto.TopClientDTO;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface IReservationService {

    ReservationResponseDTO create(ReservationRequestDTO dto);

    ReservationResponseDTO findById(Long id);

    List<ReservationResponseDTO> findAll();

    ReservationResponseDTO update(Long id, ReservationRequestDTO dto);

    void deleteById(Long id);

    // Observer : conserver cette méthode
    Reservation creerReservation(Client client);


// Exercice 3 — Recherche de réservations

    List<ReservationResponseDTO> findByClientId(Long idClient);

    List<ReservationResponseDTO> findByVehiculeIdAndStatutNot(
            Long vehiculeId, tn.esprit.autoloc.domain.enums.StatutReservation statut);

    List<ReservationResponseDTO> findByStatut(
            tn.esprit.autoloc.domain.enums.StatutReservation statut);

    List<ReservationResponseDTO> findByDateDebutBetween(
            java.time.LocalDate debut, java.time.LocalDate fin);

    List<ReservationResponseDTO> findByDateFinAfter(
            java.time.LocalDate date);

    List<ReservationResponseDTO> findByStatutAndAgenceId(
            tn.esprit.autoloc.domain.enums.StatutReservation statut, Long agenceId);

    boolean existsByVehiculeIdAndStatut(
            Long vehiculeId, tn.esprit.autoloc.domain.enums.StatutReservation statut);

    List<TopClientDTO> topClients(Pageable pageable);

}
