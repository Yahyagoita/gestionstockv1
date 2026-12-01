
package com.gestionStocks.gestionStock.controller;

import com.gestionStocks.gestionStock.dto.ArticleDto;
import com.gestionStocks.gestionStock.dto.LigneVentesDto;
import com.gestionStocks.gestionStock.dto.ResponseData;
import com.gestionStocks.gestionStock.model.LigneVentes;
import com.gestionStocks.gestionStock.repository.LigneVentesRepository;
import com.gestionStocks.gestionStock.service.ArticleService;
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
@RequestMapping(APP_ROOT + "/articles")
@Tag(name = "Articles", description = "Gestion des articles")
public class ArticleController {

    private final ArticleService articleService;
    private final LigneVentesRepository ligneVentesRepository;

    public ArticleController(ArticleService articleService, LigneVentesRepository ligneVentesRepository) {
        this.articleService = articleService;
        this.ligneVentesRepository = ligneVentesRepository;
    }

    @PostMapping(
            value = "/create",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Créer un article")
    public ResponseEntity<ResponseData<ArticleDto>> save(
            @RequestBody ArticleDto dto) {

        ArticleDto article = articleService.save(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseData<>(
                        String.format(ResponseMessages.CREATED, "Article"),
                        article
                ));
    }

    // MODIFICATION
    @PutMapping(
            value = "/modifie/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Modifier un article")
    public ResponseEntity<ResponseData<ArticleDto>> update(
            @PathVariable Integer id,
            @RequestBody ArticleDto dto) {

        dto.setId(id);

        ArticleDto article = articleService.update(dto);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.UPDATED, "Article"),
                        article
                )
        );
    }

    // RECHERCHE PAR NOM
    @GetMapping(
            value = "/find-by-nom-Entreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher un article par nom")
    public ResponseEntity<ResponseData<ArticleDto>> findByNom(
            @RequestParam String nom, @RequestParam Integer idEntre) {

        ArticleDto article =
                articleService.findByNomAndIdEntreprise(nom, idEntre);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Article"),
                        article
                )
        );
    }

    // RECHERCHE PAR CODE
    @GetMapping(
            value = "/find-by-code",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Rechercher un article par code")
    public ResponseEntity<ResponseData<ArticleDto>> findByCode(
            @RequestParam String codeArticle,
            @RequestParam Integer idEntre) {

        ArticleDto article =
                articleService.findByCodeArticleAndIdEntreprise(codeArticle, idEntre);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Article"),
                        article
                )
        );
    }

    // RECHERCHE PAR CATEGORIE ET ENTREPRISE
    @GetMapping(
            value = "/by-category",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(summary = "Lister les articles par catégorie et entreprise")
    public ResponseEntity<ResponseData<List<ArticleDto>>> findByCategorieAndEntreprise(
            @RequestParam Integer idCategorie,
            @RequestParam Integer idEntreprise) {

        List<ArticleDto> articles =
                articleService.findAllArticleByIdCategory(idCategorie, idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Articles"),
                        articles
                )
        );
    }
    @GetMapping(
            value = "/findAll-entreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    // Tous les articles by entreprise
    @Operation(summary = "Lister tous les articles de entreprise")
    public ResponseEntity<ResponseData<List<ArticleDto>>> findAllByEntreprise(
            @RequestParam Integer idEntreprise) {

        List<ArticleDto> articles =
                articleService.findAllByEntreprise(idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Articles"),
                        articles
                )
        );
    }
    //Historique par Article
    @GetMapping(
            value = "/HistoriqueByArticle-entreprise",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
     @Operation(summary = "Historique des articles de entreprise")
    public ResponseEntity<ResponseData<List<LigneVentesDto>>> findHistoriqueVentesParArticle(
            @RequestParam Integer idArticle, @RequestParam Integer idEntreprise) {

        List<LigneVentesDto> historiqueVentesParArticle =
                articleService.findHistoriqueVentesParArticle(idArticle,idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.FOUND, "Articles"),
                        historiqueVentesParArticle
                )
        );
    }

    // SUPPRESSION
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "Supprimer un article")
    public ResponseEntity<ResponseData<Void>> delete(
            @PathVariable Integer id,
            @RequestParam Integer idEntreprise) {

        articleService.delete(id, idEntreprise);

        return ResponseEntity.ok(
                new ResponseData<>(
                        String.format(ResponseMessages.DELETED, "Article"),
                        null
                )
        );
    }
}
