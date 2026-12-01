
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.LigneVentesDto;
import com.gestionStocks.gestionStock.dto.VentesDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.service.VenteService;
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
@RequestMapping(APP_ROOT + "/ventes")
@Tag(name = "Ventes", description = "Gestion des ventes")
public class VentesController {

    private final VenteService venteService;

    public VentesController(VenteService venteService) {
        this.venteService = venteService;
    }

    // CREATION D'UNE VENTE
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer une vente")
    public ResponseEntity<ResponseData<VentesDto>> save(
            @RequestBody VentesDto dto) {

        VentesDto vente = venteService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Vente"),
                        vente
                ));
    }

    // MODIFICATION D'UNE VENTE
    @PutMapping(
            value = "/modifie/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier une vente")
    public ResponseEntity<ResponseData<VentesDto>> update(
            @PathVariable Integer id,
            @RequestBody VentesDto dto) {

        dto.setId(id);

        VentesDto vente = venteService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Vente"),
                        vente
                )
        );
    }

    // LISTE DE TOUTES LES VENTES
    @GetMapping(
            value = "/listeVentes",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister toutes les ventes")
    public ResponseEntity<ResponseData<List<VentesDto>>> findAll() {

        List<VentesDto> ventes = venteService.findAll();

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Ventes"),
                        ventes
                )
        );
    }

    // LISTE DES VENTES PAR ENTREPRISE
    @GetMapping(
            value = "/listeVentesByEntreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister toutes les ventes par entreprise")
    public ResponseEntity<ResponseData<List<VentesDto>>> findByVenetesEntreprise(
            @RequestParam Integer id) {

        List<VentesDto> ventes = venteService.findAllByEntreprise(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Ventes"),
                        ventes
                )
        );
    }

    // HISTORIQUE DES VENTES
    @GetMapping(
            value = "/historique/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Consulter l'historique d'une vente")
    public ResponseEntity<ResponseData<List<LigneVentesDto>>> historique(
            @PathVariable Integer id) {

        List<LigneVentesDto> historique = venteService.historique(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Historique des ventes"),
                        historique
                )
        );
    }

    // SUPPRESSION D'UNE VENTE
    @DeleteMapping(
            value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Supprimer une vente")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        venteService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Vente"),
                        null
                )
        );
    }
}
