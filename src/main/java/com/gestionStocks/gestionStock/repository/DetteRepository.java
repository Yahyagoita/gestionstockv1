package com.gestionStocks.gestionStock.repository;

import com.gestionStocks.gestionStock.model.Dette;
import com.gestionStocks.gestionStock.model.Ventes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetteRepository extends JpaRepository<Dette,Integer> {
    List<Dette> findByClient_IdAndIdEntreprise(Integer idClient, Integer idEntreprise);
    List<Dette> findAllByIdEntreprise(Integer idEntreprise);
    Optional<Ventes> findByVentes(Ventes ventes);
    List<Dette> findByVentes_Id(Integer idVente);
    @Query("""
    SELECT d FROM Dette d
    WHERE d.idEntreprise = :idEntreprise
    AND d.montantRestant > 0
    AND d.date = (
        SELECT MAX(d2.date)
        FROM Dette d2
        WHERE d2.client.id = d.client.id
        AND d2.idEntreprise = :idEntreprise
    )
""")
    List<Dette> findDerniereDetteParClient(
            @Param("idEntreprise") Integer idEntreprise
    );
    @Query("""
    SELECT d FROM Dette d
    WHERE d.idEntreprise = :idEntreprise
    AND d.client.id = :idClient
    AND d.montantRestant > 0
    AND d.date = (
        SELECT MAX(d2.date)
        FROM Dette d2
        WHERE d2.client.id = :idClient
        AND d2.idEntreprise = :idEntreprise
    )
""")
    Optional<Dette> findDerniereDetteParClient(
            @Param("idEntreprise") Integer idEntreprise,
            @Param("idClient") Integer idClient
    );
}
