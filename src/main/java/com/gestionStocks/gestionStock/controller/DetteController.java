
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.DetteDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.service.DetteService;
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
@RequestMapping(APP_ROOT + "/Dette")
@Tag(name = "Dettes", description = "Gestion des dettes")
public class DetteController {

    private final DetteService detteService;

    public DetteController(DetteService detteService) {
        this.detteService = detteService;
    }

    // CREATION / RECOUVREMENT
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer une dette")
    public ResponseEntity<ResponseData<DetteDto>> save(
            @RequestBody DetteDto dto) {

        DetteDto dette = detteService.recouvrement(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Dette"),
                        dette
                ));
    }

    // MODIFICATION / RECOUVREMENT
    @PutMapping(
            value = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier une dette")
    public ResponseEntity<ResponseData<DetteDto>> update(
            @RequestBody DetteDto dto) {

        DetteDto dette = detteService.updaterecouvrement(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Dette"),
                        dette
                )
        );
    }

    // RECHERCHE DES DETTES PAR CLIENT ET ENTREPRISE
    @GetMapping(
            value = "/findByclient/{idcl}/{idEntre}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher les dettes d'un client")
    public ResponseEntity<ResponseData<List<DetteDto>>> findBydetteclient(
            @PathVariable Integer idcl,
            @PathVariable Integer idEntre) {

        List<DetteDto> dettes =
                detteService.findByIdclientAndIdEntreprise(idcl, idEntre);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Dettes"),
                        dettes
                )
        );
    }

    // RECHERCHE DE TOUTES LES DETTES D'UNE ENTREPRISE
    @GetMapping(
            value = "/findByAllclient/{idEntre}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister toutes les dettes d'une entreprise")
    public ResponseEntity<ResponseData<List<DetteDto>>> findByAlldetteclient(
            @PathVariable Integer idEntre) {

        List<DetteDto> dettes =
                detteService.findAllEntreprise(idEntre);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Dettes"),
                        dettes
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer une dette")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        detteService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Dette"),
                        null
                )
        );
    }
}
