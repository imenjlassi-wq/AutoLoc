
package tn.esprit.autoloc.service;

import java.util.List;
import java.util.Optional;

import tn.esprit.autoloc.web.dto.ClientDTO;

public interface IClientService {

    ClientDTO create(ClientDTO dto);

    ClientDTO findById(Long id);

    List<ClientDTO> findAll();

    ClientDTO update(Long id, ClientDTO dto);

    void deleteById(Long id);


    Optional<ClientDTO> findByEmail(String email);

    Optional<ClientDTO> findByNumPermis(String numPermis);

    List<ClientDTO> findByNomContaining(String nom);

    boolean existsByEmail(String email);

}
