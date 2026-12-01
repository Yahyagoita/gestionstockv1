
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.RoleDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.service.RoleService;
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
@RequestMapping(APP_ROOT + "/roles")
@Tag(name = "Rôles", description = "Gestion des rôles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // CREATION
    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer un rôle")
    public ResponseEntity<ResponseData<RoleDto>> create(
            @RequestBody RoleDto dto) {

        RoleDto role = roleService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Rôle"),
                        role
                ));
    }

    // MODIFICATION
    @PutMapping(
            value = "/modifie",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier un rôle")
    public ResponseEntity<ResponseData<RoleDto>> update(
            @RequestBody RoleDto dto) {

        RoleDto role = roleService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Rôle"),
                        role
                )
        );
    }

    // RECHERCHE PAR NOM ET ENTREPRISE
    @GetMapping(
            value = "/liste-roles",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les rôles par nom et entreprise")
    public ResponseEntity<ResponseData<List<RoleDto>>> listeRole(
            @RequestParam String nom,
            @RequestParam Integer idEntreprise) {

        List<RoleDto> roles =
                roleService.findByNomRoleAndIdEntreprise(nom, idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Rôles"),
                        roles
                )
        );
    }

    // RECHERCHE DES ROLES PAR ENTREPRISE
    @GetMapping(
            value = "/liste-rolesByEntreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les rôles d'une entreprise")
    public ResponseEntity<ResponseData<List<RoleDto>>> listeRoleByEntreprise(
            @RequestParam Integer idEntreprise) {

        List<RoleDto> roles =
                roleService.findAllByEntreprise(idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Rôles"),
                        roles
                )
        );
    }

    // RECHERCHE PAR ID
    @GetMapping(
            value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher un rôle par ID")
    public ResponseEntity<ResponseData<RoleDto>> findById(
            @PathVariable Integer id) {

        RoleDto role = roleService.findById(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Rôle"),
                        role
                )
        );
    }

    // RECHERCHE DE TOUS LES ROLES
    @GetMapping(
            value = "/all",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister tous les rôles")
    public ResponseEntity<ResponseData<List<RoleDto>>> findAll() {

        List<RoleDto> roles = roleService.findAll();

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Rôles"),
                        roles
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un rôle")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id) {

        roleService.delete(id);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Rôle"),
                        null
                )
        );
    }
}
