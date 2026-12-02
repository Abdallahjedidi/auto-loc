package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.services.IClient;


import java.util.List;

@RestController
@RequestMapping("/api/controller")
@RequiredArgsConstructor
public class ClientController {
    private final IClient iClient;

    @PostMapping("/AddClient")
    public Client ajouterClient(@RequestBody Client client){
        return iClient.ajouterClient(client);
    }
    @GetMapping("/getAllClients")
    public List<Client> getAllClientsClients(){
        return iClient.recuppererClient();
    }
    @GetMapping("/GetClient/{idClient}")
    public Client getClient(@PathVariable("idClient") Long id){
        return iClient.recupererClientById(id);
    }
    @DeleteMapping("/DeleteClient/{idClient}")
    public void supprimerClient(@PathVariable("idClient") Long idClient){
        iClient.supprimerClient(idClient);
    }

}
