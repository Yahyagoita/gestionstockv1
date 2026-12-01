
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.MvtStckDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.model.TypeMvt;
import com.gestionStocks.gestionStock.service.MvtStckService;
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
@RequestMapping(APP_ROOT + "/mvtStock")
@Tag(name = "Mouvements de stock", description = "Gestion des mouvements de stock")
public class MvtStckController {

    private final MvtStckService mvtStckService;

    public MvtStckController(MvtStckService mvtStckService) {
        this.mvtStckService = mvtStckService;
    }

    // CREATION D'UN MOUVEMENT DE STOCK
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer une entrée ou sortie de stock")
    public ResponseEntity<ResponseData<MvtStckDto>> save(
            @RequestBody MvtStckDto dto) {

        MvtStckDto mouvement = mvtStckService.saveEntreeSORTIE(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Mouvement de stock"),
                        mouvement
                ));
    }

    // MODIFICATION D'UN MOUVEMENT DE STOCK
    @PutMapping(
            value = "/update",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier un mouvement de stock")
    public ResponseEntity<ResponseData<MvtStckDto>> update(
            @RequestBody MvtStckDto dto) {

        MvtStckDto mouvement = mvtStckService.updateEntreeSortie(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Mouvement de stock"),
                        mouvement
                )
        );
    }

    // LISTE DES ENTREES OU SORTIES PAR ENTREPRISE ET TYPE
    @GetMapping(
            value = "/ListeENTREouSORTIE/{idEntreprise}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les entrées ou sorties de stock par entreprise et type")
    public ResponseEntity<ResponseData<List<MvtStckDto>>> listMvtENTREouSORTIE(
            @PathVariable Integer idEntreprise,
            @RequestParam TypeMvt typeMvt) {

        List<MvtStckDto> mouvements =
                mvtStckService.findAllByEntrepriseByType(idEntreprise, typeMvt);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Mouvements de stock"),
                        mouvements
                )
        );
    }

    // LISTE DE TOUS LES MOUVEMENTS PAR ENTREPRISE
    @GetMapping(
            value = "/ListeMvt/{idEntreprise}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister tous les mouvements de stock d'une entreprise")
    public ResponseEntity<ResponseData<List<MvtStckDto>>> listMvt(
            @PathVariable Integer idEntreprise) {

        List<MvtStckDto> mouvements =
                mvtStckService.findAllByEntreprise(idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Mouvements de stock"),
                        mouvements
                )
        );
    }

    // SUPPRESSION D'UN MOUVEMENT DE STOCK
    @DeleteMapping(
            value = "/delete/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Supprimer un mouvement de stock")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        mvtStckService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Mouvement de stock"),
                        null
                )
        );
    }
}
