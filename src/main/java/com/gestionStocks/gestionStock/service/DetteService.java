package com.gestionStocks.gestionStock.service;

import com.gestionStocks.gestionStock.dto.DetteDto;
import com.gestionStocks.gestionStock.dto.EntrepriseDto;
import com.gestionStocks.gestionStock.model.Dette;

import java.util.List;

public interface DetteService {
    DetteDto recouvrement(DetteDto dto);
    DetteDto updaterecouvrement(DetteDto dto);
    List<DetteDto> findByIdclientHistoriqueAndIdEntreprise(Integer idClient, Integer idEntre);
    List<DetteDto> findDerniereDetteEntreprise(Integer idEntre);
    List<DetteDto> findAllDetteEntreprise(Integer idEntre);
    DetteDto findDerniereDetteParClient(Integer idEntreprise, Integer idClient);
    void delete(Integer id);
}
