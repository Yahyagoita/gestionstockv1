
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.ClientDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.service.ClientService;
import com.gestionStocks.gestionStock.utils.ResponseMessages;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.gestionStocks.gestionStock.utils.Constante.APP_ROOT;

@RestController
@RequestMapping(APP_ROOT + "/client")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // CREATION
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer un client")
    public ResponseEntity<ResponseData<ClientDto>> save(
            @RequestBody ClientDto dto) {

        ClientDto client = clientService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Client"),
                        client
                ));
    }

    // MODIFICATION
    @PutMapping(
            value = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier un client")
    public ResponseEntity<ResponseData<ClientDto>> update(
            @RequestBody ClientDto dto) {

        ClientDto client = clientService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Client"),
                        client
                )
        );
    }

    // RECHERCHE DE TOUS LES CLIENTS PAR ENTREPRISE
    @GetMapping(
            value = "/findAllClientByEntreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les clients d'une entreprise")
    public ResponseEntity<ResponseData<List<ClientDto>>> findAllclient(
            @RequestParam Integer id) {

        List<ClientDto> clients = clientService.findByEntre(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Clients"),
                        clients
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un client")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        clientService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Client"),
                        null
                )
        );
    }
}
