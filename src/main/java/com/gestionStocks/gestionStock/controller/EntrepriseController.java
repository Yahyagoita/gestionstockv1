
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.EntrepriseDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.model.Entreprise;
import com.gestionStocks.gestionStock.service.EntrepriseService;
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
@RequestMapping(APP_ROOT + "/entreprises")
@Tag(name = "Entreprises", description = "Gestion des entreprises")
public class EntrepriseController {

    private final EntrepriseService entrepriseService;

    public EntrepriseController(EntrepriseService entrepriseService) {
        this.entrepriseService = entrepriseService;
    }

    // CREATION
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer une entreprise")
    public ResponseEntity<ResponseData<EntrepriseDto>> create(
            @RequestBody EntrepriseDto dto) {

        EntrepriseDto entreprise = entrepriseService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Entreprise"),
                        entreprise
                ));
    }

    // MODIFICATION
    @PutMapping(
            value = "/modifie",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier une entreprise")
    public ResponseEntity<ResponseData<EntrepriseDto>> update(
            @RequestBody EntrepriseDto dto) {

        EntrepriseDto entreprise = entrepriseService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Entreprise"),
                        entreprise
                )
        );
    }

    // RECHERCHE PAR ID
    @GetMapping(
            value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher une entreprise par ID")
    public ResponseEntity<ResponseData<EntrepriseDto>> findById(
            @PathVariable Integer id) {
        EntrepriseDto entreprise = entrepriseService.findById(id);
        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Entreprise"),
                        entreprise
                )
        );
    }

    @GetMapping(
            value = "/All",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister tous les entreprises ")
    public ResponseEntity<ResponseData<List<EntrepriseDto>>> findAll() {
        List<EntrepriseDto> entreprises = entrepriseService.findByAll();
        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Entreprise"),
                        entreprises
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une entreprise")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        entrepriseService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Entreprise"),
                        null
                )
        );
    }
}
