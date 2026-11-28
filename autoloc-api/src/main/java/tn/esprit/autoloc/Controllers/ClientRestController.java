package tn.esprit.autoloc.Controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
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
