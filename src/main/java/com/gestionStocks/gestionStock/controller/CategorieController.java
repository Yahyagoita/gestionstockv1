
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.CategorieDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.service.CategorieService;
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
@RequestMapping(APP_ROOT + "/categories")
@Tag(name = "Catégories", description = "Gestion des catégories")
public class CategorieController {

    private final CategorieService categorieService;

    public CategorieController(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    // CREATION
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer une catégorie")
    public ResponseEntity<ResponseData<CategorieDto>> save(
            @RequestBody CategorieDto dto) {

        CategorieDto categorie = categorieService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Catégorie"),
                        categorie
                ));
    }

    // MODIFICATION
    @PutMapping(
            value = "/modifie",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier une catégorie")
    public ResponseEntity<ResponseData<CategorieDto>> update(
            @RequestBody CategorieDto dto) {

        CategorieDto categorie = categorieService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Catégorie"),
                        categorie
                )
        );
    }

    // RECHERCHE DE TOUTES LES CATEGORIES
    @GetMapping(
            value = "/findAll",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister toutes les catégories")
    public ResponseEntity<ResponseData<List<CategorieDto>>> findAll() {

        List<CategorieDto> categories = categorieService.findAll();

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Catégories"),
                        categories
                )
        );
    }

    // RECHERCHE PAR ID
    @GetMapping(
            value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher une catégorie par ID")
    public ResponseEntity<ResponseData<CategorieDto>> findById(
            @PathVariable Integer id) {

        CategorieDto categorie = categorieService.findById(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Catégorie"),
                        categorie
                )
        );
    }

    // RECHERCHE PAR ENTREPRISE
    @GetMapping(
            value = "/by-entrepriseCategoryListe/{idEntreprise}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les catégories d'une entreprise")
    public ResponseEntity<ResponseData<List<CategorieDto>>> findByIdEntreprise(
            @PathVariable Integer idEntreprise) {

        List<CategorieDto> categories =
                categorieService.findByIdEntreprise(idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Catégories"),
                        categories
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer une catégorie")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        categorieService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Catégorie"),
                        null
                )
        );
    }
}
