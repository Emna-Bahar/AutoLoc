package tn.esprit.autoloc.Controllers;


import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.Services.IClientServices;
import tn.esprit.autoloc.domain.Client;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Client")
public class ClientRestController {
    private final IClientServices clientServices;

    @PostMapping("/ajouterClient")
    Client ajouterClient(@RequestBody Client client) {
        return clientServices.create(client);
    }

    @GetMapping("/afficherClient/{idClient}")
    Client afficherClient(@PathVariable("idClient") Long id) {
        return clientServices.getClient(id);
    }

    @PostMapping("/ajouterClientDTO")
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClientDTO(@Valid @RequestBody ClientRequestDto clientRequestDto) {
        return clientServices.createClientDTO(clientRequestDto);
    }

    @GetMapping("/getClientDTO/{idClient}")
    public ClientResponseDto getClientDTO(@PathVariable("idClient") Long idClient) {
        return clientServices.getClientDTO(idClient);
    }


    @GetMapping("/afficherListClient")
    List<Client> afficherListClient() {
        return clientServices.getClients();
    }

    @PutMapping("/modifierClient/{idClient}")
    Client modifierClient(@RequestBody Client client, @PathVariable("idClient") Long id) {
        return clientServices.updateClient(client, id);
    }

    @DeleteMapping("/supprimerClient/{idClient}")
    void supprimerClient(@PathVariable("idClient") Long id) {
        clientServices.deleteClient(id);
    }
}
