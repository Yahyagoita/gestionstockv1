package com.gestionStocks.gestionStock.service;

import com.gestionStocks.gestionStock.dto.DetteDto;
import com.gestionStocks.gestionStock.dto.EntrepriseDto;
import com.gestionStocks.gestionStock.model.Dette;

import java.util.List;

public interface DetteService {
    DetteDto recouvrement(DetteDto dto);
    DetteDto updaterecouvrement(DetteDto dto);
    List<DetteDto> findByIdclientAndIdEntreprise(Integer idClient, Integer idEntre);
    List<DetteDto> findAllEntreprise(Integer idEntre);
    void delete(Integer id);
}
