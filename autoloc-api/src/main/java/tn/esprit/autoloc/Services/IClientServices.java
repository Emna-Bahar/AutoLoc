package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

public interface IClientServices {
    Client create(Client client);
    Client getClient(Long id);
    List<Client> getClients();
    Client updateClient(Client client, Long id);
    void deleteClient(Long id);
    ClientResponseDto createClientDTO(ClientRequestDto dto);
    ClientResponseDto getClientDTO(Long id);
}
