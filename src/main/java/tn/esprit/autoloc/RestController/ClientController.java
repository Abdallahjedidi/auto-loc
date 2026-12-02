package tn.esprit.autoloc.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.DTO.ClientRequestDto;
import tn.esprit.autoloc.DTO.ClientResponseDto;
import tn.esprit.autoloc.services.IClient;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {
    private final IClient iClient;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto){
        return iClient.ajouterClient(dto);
    }
    @GetMapping("/{id}")
    public ClientResponseDto getClient(@PathVariable("id") Long id){
        return iClient.recupererClientById(id);
    }
    @GetMapping
    public List<ClientResponseDto> getAllClients(){
        return iClient.recuppererClient();
    }
    @DeleteMapping("/{id}")
    public void supprimerClient(@PathVariable("id") Long id){
        iClient.supprimerClient(id);
    }
}
